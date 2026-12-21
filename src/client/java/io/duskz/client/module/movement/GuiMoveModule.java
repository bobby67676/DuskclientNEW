package io.duskz.client.module.movement;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/**
 * Lets you keep walking in GUIs (movement keys stay held while a screen is
 * open). Ported from Mochi GuiMoveModule.
 */
public class GuiMoveModule extends Module {
	public GuiMoveModule() {
		super("GUI Walk", "Allows you to move while in GUIs.", ModuleCategory.MOVEMENT);
	}

	@Override
	public void onTick() {
		// The KeyboardInputMixin checks isEnabled() each tick.
	}
}
