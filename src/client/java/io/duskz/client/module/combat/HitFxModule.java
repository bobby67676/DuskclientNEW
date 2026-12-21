package io.duskz.client.module.combat;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.LivingEntity;
import net.minecraft.particle.DustParticleEffect;
import net.minecraft.util.math.Vec3d;
import org.joml.Vector3f;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Bursts of colored particles when you land a hit. Ported from Mochi HitFXModule. */
public class HitFxModule extends Module {
	private final ModeSetting colorMode = new ModeSetting("Color Mode", "Custom", "Custom", "Rainbow", "Target HP");
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x8B5CF6);
	private final NumberSetting particleCount = new NumberSetting("Particle Count", 2.0, 60.0, 14.0, 1.0);
	private final NumberSetting particleSize = new NumberSetting("Particle Size", 0.2, 3.0, 1.0, 0.1);
	private final NumberSetting speed = new NumberSetting("Speed", 0.02, 0.6, 0.18, 0.01);
	private final NumberSetting spread = new NumberSetting("Spread", 0.0, 1.0, 0.35, 0.05);
	private final NumberSetting upwardBias = new NumberSetting("Upward Bias", 0.0, 1.0, 0.3, 0.05);
	private final NumberSetting gravity = new NumberSetting("Gravity", 0.0, 0.1, 0.02, 0.005);

	private LivingEntity lastTarget;
	private int lastHurtTime;

	public HitFxModule() {
		super("Hit FX", "Particle burst on hit.", ModuleCategory.COMBAT);
		addSettings(this.colorMode, this.customColor, this.particleCount, this.particleSize,
			this.speed, this.spread, this.upwardBias, this.gravity);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		LivingEntity target = Mc.crosshairEntity() instanceof LivingEntity le ? le : null;
		if (target == null || target == player) {
			this.lastTarget = null;
			this.lastHurtTime = 0;
			return;
		}
		boolean justHit = target.hurtTime > 0 && (this.lastTarget != target || this.lastHurtTime == 0);
		this.lastTarget = target;
		this.lastHurtTime = target.hurtTime;
		if (!justHit || Mc.world() == null) {
			return;
		}
		int baseColor;
		if (this.colorMode.is("Rainbow")) {
			baseColor = java.awt.Color.HSBtoRGB((System.currentTimeMillis() % 4000) / 4000.0f, 0.85f, 1.0f);
		} else if (this.colorMode.is("Target HP")) {
			float f = target.getMaxHealth() > 0 ? target.getHealth() / target.getMaxHealth() : 1.0f;
			baseColor = (int) (0xFF0000 + (1.0f - f) * 0x00FF00);
		} else {
			baseColor = this.customColor.getColor();
		}
		var effect = new DustParticleEffect(baseColor | 0xFF000000, this.particleSize.floatValue());
		Vec3d center = target.getSyncedPos().add(0, target.getBoundingBox().getLengthY() * 0.6, 0);
		ThreadLocalRandom rnd = ThreadLocalRandom.current();
		for (int i = 0; i < this.particleCount.intValue(); i++) {
			double vx = (rnd.nextDouble() - 0.5) * 2.0 * this.spread.getValue() * this.speed.getValue() * 3.0;
			double vz = (rnd.nextDouble() - 0.5) * 2.0 * this.spread.getValue() * this.speed.getValue() * 3.0;
			double vy = (rnd.nextDouble() * this.upwardBias.getValue() + 0.2) * this.speed.getValue() * 3.0
				- this.gravity.getValue();
			Mc.mc().particleManager.addParticle(effect,
				center.x + (rnd.nextDouble() - 0.5) * 0.6,
				center.y + (rnd.nextDouble() - 0.5) * 0.6,
				center.z + (rnd.nextDouble() - 0.5) * 0.6,
				vx, vy, vz);
		}
	}
}
