package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Sustains elytra flight by pushing along your look direction. Ported from Mochi ElytraFlyModule. */
public class ElytraFlyModule extends Module {
	private final NumberSetting speed = new NumberSetting("Speed", 0.5, 4.0, 1.6, 0.1);

	public ElytraFlyModule() {
		super("Elytra Fly", "Fly forward while gliding with an elytra.", ModuleCategory.MOVEMENT);
		addSettings(this.speed);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || !player.isFallFlying()) {
			return;
		}
		Vec3d look = player.getRotationVec(1.0f);
		Vec3d vel = player.getVelocity();
		double current = vel.length();
		double target = this.speed.getValue();
		Vec3d desired = look.multiply(target);
		// Blend toward the desired velocity so steering stays smooth.
		Vec3d next = new Vec3d(
			vel.x + (desired.x - vel.x) * 0.15,
			vel.y + (desired.y - vel.y) * 0.15,
			vel.z + (desired.z - vel.z) * 0.15);
		if (next.length() > target && current > 0.01) {
			next = next.normalize().multiply(Math.max(target, current * 0.995));
		}
		player.setVelocity(next);
	}
}
