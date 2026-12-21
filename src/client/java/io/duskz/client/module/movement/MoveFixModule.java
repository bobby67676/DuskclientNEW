package io.duskz.client.module.movement;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Keeps movement relative to your real facing when silent rotations are
 * active. Applied by the KeyboardInput mixin while this module is enabled.
 * Ported from Mochi MoveFixModule.
 */
public class MoveFixModule extends Module {
	public MoveFixModule() {
		super("Move Fix", "Fixes movement direction during silent rotations.", ModuleCategory.MOVEMENT);
	}

	/** Angle (degrees) between the silent yaw and the real yaw, or 0 when inactive. */
	public static float correctionDegrees() {
		if (Mc.player() == null || !SilentRot.isActive(Module.tickCount())) {
			return 0.0f;
		}
		float diff = SilentRot.yaw() - Mc.player().getYaw();
		while (diff > 180.0f) {
			diff -= 360.0f;
		}
		while (diff < -180.0f) {
			diff += 360.0f;
		}
		return diff;
	}
}
