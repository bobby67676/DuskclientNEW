package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Scales knockback by detecting sudden velocity spikes while hurt and
 * rescaling the velocity change since last tick. Horizontal 0 cancels
 * knockback entirely. Ported from Mochi VelocityModule.
 */
public class VelocityModule extends Module {
	private final NumberSetting horizontal = new NumberSetting("Horizontal", 0.0, 100.0, 0.0, 1.0);
	private final NumberSetting vertical = new NumberSetting("Vertical", 0.0, 100.0, 100.0, 1.0);
	private final BooleanSetting onlyWhileTargeting = new BooleanSetting("Only While Targeting", false);
	private final BooleanSetting ignoreWhileUsingItem = new BooleanSetting("Ignore While Using Item", false);

	private Vec3d previousVelocity;
	private long lastHurtTick = -100;

	public VelocityModule() {
		super("Velocity", "Adjusts the amount of knockback you take.", ModuleCategory.MOVEMENT);
		addSettings(this.horizontal, this.vertical, this.onlyWhileTargeting, this.ignoreWhileUsingItem);
	}

	boolean shouldApply(ClientPlayerEntity player) {
		if (player == null) {
			return false;
		}
		if (this.ignoreWhileUsingItem.getValue() && player.isUsingItem()) {
			return false;
		}
		if (this.onlyWhileTargeting.getValue()) {
			var aim = io.duskz.client.core.ModuleManager.getInstance() == null
				? null : io.duskz.client.core.ModuleManager.getInstance().get(io.duskz.client.module.combat.AimAssistModule.class);
			if (aim == null || io.duskz.client.module.combat.AimAssistModule.getLastTarget() == null) {
				return false;
			}
		}
		return true;
	}

	@Override
	public void onDisable() {
		this.previousVelocity = null;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			this.previousVelocity = null;
			return;
		}
		Vec3d velocity = player.getVelocity();
		if (player.hurtTime > 0) {
			this.lastHurtTick = tickCount();
		}
		boolean hurtRecently = tickCount() - this.lastHurtTick <= 2;
		if (this.previousVelocity != null && hurtRecently && shouldApply(player)) {
			double prevH = Math.hypot(this.previousVelocity.x, this.previousVelocity.z);
			double nowH = Math.hypot(velocity.x, velocity.z);
			double deltaY = velocity.y - this.previousVelocity.y;
			boolean horizontalSpike = nowH - prevH > 0.12;
			boolean verticalSpike = deltaY > 0.12 && !player.isOnGround();
			if (horizontalSpike || verticalSpike) {
				double hScale = this.horizontal.getValue() / 100.0;
				double vScale = this.vertical.getValue() / 100.0;
				double nx = this.previousVelocity.x + (velocity.x - this.previousVelocity.x) * hScale;
				double nz = this.previousVelocity.z + (velocity.z - this.previousVelocity.z) * hScale;
				double ny = this.previousVelocity.y + deltaY * vScale;
				velocity = new Vec3d(nx, ny, nz);
				player.setVelocity(velocity);
				player.velocityDirty = true;
			}
		}
		this.previousVelocity = velocity;
		this.previousVelocity = player.getVelocity();
	}
}
