package io.duskz.client.module.render;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Free-flying camera: your character stays frozen at the activation spot while
 * the camera moves with WASD + jump/sneak. Ported from Mochi FreeCamModule
 * (camera driven by the Camera mixin; the player model remains at the anchor).
 */
public class FreecamModule extends Module {
	private final NumberSetting speed = new NumberSetting("Speed", 0.2, 5.0, 1.2, 0.1);
	private final BooleanSetting sprintBoost = new BooleanSetting("Sprint Boost", true);

	private static volatile Vec3d cameraPos;
	private Vec3d anchor;
	private boolean active;

	public FreecamModule() {
		super("Freecam", "Fly the camera away from your frozen character.", ModuleCategory.RENDER);
		addSettings(this.speed, this.sprintBoost);
	}

	public static Vec3d getCameraPos() {
		return cameraPos;
	}

	public static boolean isCameraActive() {
		FreecamModule m = io.duskz.client.core.ModuleManager.getInstance() == null
			? null : io.duskz.client.core.ModuleManager.getInstance().get(FreecamModule.class);
		return m != null && m.active && cameraPos != null;
	}

	@Override
	public void onEnable() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			this.active = false;
			return;
		}
		this.anchor = player.getSyncedPos();
		this.active = true;
		cameraPos = player.getEyePos();
	}

	@Override
	public void onDisable() {
		this.active = false;
		cameraPos = null;
		this.anchor = null;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || !this.active || this.anchor == null || cameraPos == null) {
			return;
		}
		// Freeze the character at the anchor spot.
		player.setPos(this.anchor.x, this.anchor.y, this.anchor.z);
		player.setVelocity(Vec3d.ZERO);
		player.fallDistance = 0.0f;

		var options = Mc.mc().options;
		double yawRad = Math.toRadians(player.getYaw());
		double pitchRad = Math.toRadians(player.getPitch());
		Vec3d forward = new Vec3d(-Math.sin(yawRad) * Math.cos(pitchRad), -Math.sin(pitchRad), Math.cos(yawRad) * Math.cos(pitchRad));
		Vec3d right = new Vec3d(-forward.z, 0, forward.x);
		if (right.lengthSquared() > 1.0E-6) {
			right = right.normalize();
		} else {
			right = Vec3d.ZERO;
		}
		double moveSpeed = this.speed.getValue() * 0.35;
		if (this.sprintBoost.getValue() && options.sprintKey.isPressed()) {
			moveSpeed *= 2.5;
		}
		Vec3d move = Vec3d.ZERO;
		if (options.forwardKey.isPressed()) {
			move = move.add(forward);
		}
		if (options.backKey.isPressed()) {
			move = move.subtract(forward);
		}
		if (options.leftKey.isPressed()) {
			move = move.subtract(right);
		}
		if (options.rightKey.isPressed()) {
			move = move.add(right);
		}
		if (options.jumpKey.isPressed()) {
			move = move.add(0, 1, 0);
		}
		if (options.sneakKey.isPressed()) {
			move = move.add(0, -1, 0);
		}
		if (move.lengthSquared() > 0) {
			cameraPos = cameraPos.add(move.normalize().multiply(moveSpeed));
		}
	}
}
