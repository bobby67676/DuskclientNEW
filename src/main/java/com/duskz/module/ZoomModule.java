package com.duskz.module;

import com.duskz.DuskZClient;

/** Hold the zoom key to zoom the camera in. */
public class ZoomModule extends Module {
	private static final float TARGET_FOV = 0.32F;
	private static float current = 1.0F;
	private static boolean zooming;
	private static boolean mixinApplied;

	public ZoomModule() {
		super("Zoom", "Hold the zoom key (C by default) to zoom the camera");
	}

	@Override
	public void tick() {
		zooming = DuskZClient.getZoomKey() != null && DuskZClient.getZoomKey().isDown();
	}

	@Override
	protected void onDisable() {
		zooming = false;
	}

	/** Set by the camera mixin the first time the field of view is calculated. */
	public static void markMixinApplied() {
		mixinApplied = true;
	}

	public static boolean isMixinApplied() {
		return mixinApplied;
	}

	/** Called from the Camera mixin for every rendered frame. */
	public static float modifyFov(float fov) {
		float target = zooming ? TARGET_FOV : 1.0F;
		current += (target - current) * 0.4F;
		return fov * current;
	}
}
