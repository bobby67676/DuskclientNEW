package io.duskz.client.util;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.world.ClientWorld;
import net.minecraft.entity.Entity;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.text.Text;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.hit.HitResult;
import net.minecraft.util.math.Box;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.RaycastContext;

/** Small shared accessors/helpers so module code stays free of repetitive null checks. */
public final class Mc {
	private Mc() {
	}

	public static MinecraftClient mc() {
		return MinecraftClient.getInstance();
	}

	public static ClientPlayerEntity player() {
		MinecraftClient client = mc();
		return client == null ? null : client.player;
	}

	public static ClientWorld world() {
		MinecraftClient client = mc();
		return client == null ? null : client.world;
	}

	public static boolean inGame() {
		return player() != null && world() != null;
	}

	public static long windowHandle() {
		MinecraftClient client = mc();
		if (client == null || client.getWindow() == null) {
			return 0L;
		}
		return client.getWindow().getHandle();
	}

	public static void sendMessage(String message) {
		ClientPlayerEntity p = player();
		if (p != null) {
			p.sendMessage(Text.literal(message), false);
		}
	}

	public static void sendClientCommand(String command) {
		MinecraftClient client = mc();
		if (client != null && client.getNetworkHandler() != null) {
			client.getNetworkHandler().sendChatCommand(command);
		}
	}

	public static void playUiClick(float pitch, float volume) {
		MinecraftClient client = mc();
		if (client == null || client.getSoundManager() == null) {
			return;
		}
		float v = MathHelper.clamp(volume, 0.0f, 2.0f);
		float p = MathHelper.clamp(pitch, 0.1f, 3.0f);
		client.getSoundManager().play(new PositionedSoundInstance(SoundEvents.UI_BUTTON_CLICK, SoundCategory.MASTER, v, p));
	}

	/** Minecraft yaw (degrees) needed to look from {@code from} toward {@code to}. */
	public static float yawTo(Vec3d from, Vec3d to) {
		double dx = to.x - from.x;
		double dz = to.z - from.z;
		return (float) Math.toDegrees(Math.atan2(-dx, dz));
	}

	/** Minecraft pitch (degrees, positive = down) needed to look from {@code from} toward {@code to}. */
	public static float pitchTo(Vec3d from, Vec3d to) {
		double dx = to.x - from.x;
		double dy = to.y - from.y;
		double dz = to.z - from.z;
		double horiz = Math.sqrt(dx * dx + dz * dz);
		return (float) Math.toDegrees(Math.atan2(-dy, horiz));
	}

	public static float angleDifference(float a, float b) {
		return MathHelper.wrapDegrees(a - b);
	}

	/** Closest point inside {@code box} to {@code point} (used for hitbox aim points). */
	public static Vec3d closestPointOnBox(Box box, Vec3d point) {
		double x = MathHelper.clamp(point.x, box.minX, box.maxX);
		double y = MathHelper.clamp(point.y, box.minY, box.maxY);
		double z = MathHelper.clamp(point.z, box.minZ, box.maxZ);
		return new Vec3d(x, y, z);
	}

	/** Whether there is a clear line of sight from the local player's eyes to the target's eyes. */
	public static boolean hasLineOfSight(Entity target) {
		ClientPlayerEntity p = player();
		ClientWorld w = world();
		if (p == null || w == null || target == null) {
			return false;
		}
		Vec3d start = p.getEyePos();
		Vec3d end = target.getEyePos();
		BlockHitResult hit = w.raycast(new RaycastContext(start, end, RaycastContext.ShapeType.COLLIDER, RaycastContext.FluidHandling.NONE, p));
		if (hit.getType() == HitResult.Type.MISS) {
			return true;
		}
		// Blocked only if the wall is clearly in front of the target.
		return hit.getPos().distanceTo(start) >= end.distanceTo(start) - 0.35;
	}

	/** The entity currently under the crosshair, or null. */
	public static Entity crosshairEntity() {
		MinecraftClient client = mc();
		if (client == null || client.crosshairTarget == null) {
			return null;
		}
		if (client.crosshairTarget instanceof net.minecraft.util.hit.EntityHitResult ehr) {
			return ehr.getEntity();
		}
		return null;
	}

	public static BlockHitResult crosshairBlock() {
		MinecraftClient client = mc();
		if (client != null && client.crosshairTarget instanceof BlockHitResult bhr) {
			return bhr;
		}
		return null;
	}

	public static float distanceToPlayer(Entity entity) {
		ClientPlayerEntity p = player();
		if (p == null || entity == null) {
			return Float.MAX_VALUE;
		}
		return p.distanceTo(entity);
	}
}
