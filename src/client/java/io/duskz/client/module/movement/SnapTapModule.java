package io.duskz.client.module.movement;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/**
 * Prioritizes the most recently pressed movement direction (SnapTap).
 * The KeyboardInput mixin reads {@link #lastDirection} while this is enabled.
 * Ported from Mochi SnapTapModule.
 */
public class SnapTapModule extends Module {
	/** +1 = forward, -1 = backward, 0 = none. */
	public static volatile int lastDirection;

	public SnapTapModule() {
		super("Snap Tap", "Prioritizes the last direction key you pressed.", ModuleCategory.MOVEMENT);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null || Mc.mc().options == null) {
			return;
		}
		boolean fwd = Mc.mc().options.forwardKey.isPressed();
		boolean back = Mc.mc().options.backKey.isPressed();
		if (fwd && !back) {
			lastDirection = 1;
		} else if (back && !fwd) {
			lastDirection = -1;
		} else if (!fwd && !back) {
			lastDirection = 0;
		}
	}
}
