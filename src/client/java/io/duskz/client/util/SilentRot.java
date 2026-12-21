package io.duskz.client.util;

/**
 * Holds the current "silent" rotation (sent to the server in movement packets
 * without moving the camera). Used by Aim Assist silent mode and by Move Fix.
 */
public final class SilentRot {
	private static float yaw;
	private static float pitch;
	private static boolean active;
	private static long lastSetTick = -100;

	private SilentRot() {
	}

	public static void set(float newYaw, float newPitch, long tick) {
		yaw = newYaw;
		pitch = newPitch;
		active = true;
		lastSetTick = tick;
	}

	public static void clear() {
		active = false;
	}

	public static boolean isActive(long tick) {
		// Expire stale rotations shortly after the owner stops refreshing them.
		return active && tick - lastSetTick <= 3;
	}

	public static boolean isActiveEver() {
		return active;
	}

	public static float yaw() {
		return yaw;
	}

	public static float pitch() {
		return pitch;
	}
}
