package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec2f;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Ground strafe-speed boost. Experimental client-side speed; servers with
 * movement checks will rubber-band. Ported from Anubis SpeedModule.
 */
public class SpeedModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Strafe", "Strafe", "Low Hop");
	private final NumberSetting speed = new NumberSetting("Speed", 0.2, 3.0, 0.42, 0.01);
	private final BooleanSetting onlyOnGround = new BooleanSetting("Only On Ground", true);

	public SpeedModule() {
		super("Speed", "Increases your movement speed on the ground.", ModuleCategory.MOVEMENT);
		addSettings(this.mode, this.speed, this.onlyOnGround);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.onlyOnGround.getValue() && !player.isOnGround()) {
			return;
		}
		if (player.isSneaking() || player.isFallFlying() || player.isTouchingWater() || player.isInLava()) {
			return;
		}
		Vec2f input = player.input.getMovementInput();
		if (input.lengthSquared() < 0.01f) {
			return;
		}
		double yawRad = Math.toRadians(player.getYaw());
		double mx = input.x * Math.cos(yawRad) - input.y * Math.sin(yawRad);
		double mz = input.y * Math.cos(yawRad) + input.x * Math.sin(yawRad);
		// Vanilla movement vector: x = strafe, y = forward. Rotate into world space.
		double wx = -Math.sin(yawRad) * input.y + Math.cos(yawRad) * input.x;
		double wz = Math.cos(yawRad) * input.y + Math.sin(yawRad) * input.x;
		double len = Math.sqrt(wx * wx + wz * wz);
		if (len < 1.0E-6) {
			return;
		}
		double s = this.speed.getValue();
		double vy = player.getVelocity().y;
		if (this.mode.is("Low Hop") && player.isOnGround()) {
			vy = Math.max(vy, 0.32);
		}
		player.setVelocity(new Vec3d(wx / len * s, vy, wz / len * s));
	}
}
