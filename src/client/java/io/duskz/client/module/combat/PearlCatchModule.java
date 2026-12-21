package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.EnderPearlEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Flicks your aim at incoming enemy ender pearls. Experimental.
 * Ported from Mochi PearlCatchModule.
 */
public class PearlCatchModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Aim", "Aim", "Block");
	private final BooleanSetting silentAim = new BooleanSetting("Silent Aim", true);
	private final NumberSetting flickSpeed = new NumberSetting("Flick Speed", 0.1, 1.0, 0.5, 0.05);
	private final NumberSetting minDelayMs = new NumberSetting("Min Delay (ms)", 0.0, 1000.0, 50.0, 5.0);
	private final NumberSetting maxDelayMs = new NumberSetting("Max Delay (ms)", 0.0, 2000.0, 200.0, 5.0);
	private final NumberSetting spawnWaitMs = new NumberSetting("Spawn Wait (ms)", 0.0, 1000.0, 80.0, 5.0);
	private final NumberSetting maxCatchTimeMs = new NumberSetting("Max Catch Time (ms)", 100.0, 5000.0, 1500.0, 50.0);

	private Entity tracked;
	private long trackedSince;
	private long flickAt = -1;

	public PearlCatchModule() {
		super("Pearl Catch", "Flicks your aim at incoming enemy pearls.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.mode, this.silentAim, this.flickSpeed, this.minDelayMs, this.maxDelayMs, this.spawnWaitMs, this.maxCatchTimeMs);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null) {
			this.tracked = null;
			return;
		}
		if (this.tracked != null && (this.tracked.isRemoved() || !this.tracked.isAlive()
			|| System.currentTimeMillis() - this.trackedSince > this.maxCatchTimeMs.getValue())) {
			this.tracked = null;
			this.flickAt = -1;
			SilentRot.clear();
		}
		if (this.tracked == null) {
			for (Entity e : Mc.world().getEntities()) {
				if (e instanceof EnderPearlEntity pearl && pearl.getOwner() != player
					&& player.distanceTo(pearl) < 16.0) {
					this.tracked = pearl;
					this.trackedSince = System.currentTimeMillis();
					double min = this.minDelayMs.getValue();
					double max = Math.max(min, this.maxDelayMs.getValue());
					this.flickAt = this.trackedSince + (long) this.spawnWaitMs.getValue()
						+ (long) java.util.concurrent.ThreadLocalRandom.current().nextDouble(min, max + 1.0);
					break;
				}
			}
			return;
		}
		if (System.currentTimeMillis() < this.flickAt) {
			return;
		}
		Vec3d target = this.tracked.getSyncedPos();
		float yaw = Mc.yawTo(player.getEyePos(), target);
		float pitch = Mc.pitchTo(player.getEyePos(), target);
		if (this.silentAim.getValue()) {
			SilentRot.set(yaw, pitch, tickCount());
		} else {
			float k = this.flickSpeed.floatValue();
			player.setYaw(player.getYaw() + Mc.angleDifference(player.getYaw(), yaw) * k);
			player.setPitch(player.getPitch() + (pitch - player.getPitch()) * k);
		}
	}
}
