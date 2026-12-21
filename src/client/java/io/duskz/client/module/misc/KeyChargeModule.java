package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/**
 * While enabled and the bind is held, holds the use key down (charges
 * trident/bow and keeps eating/drinking). From the reference GUI's Misc
 * column ("Key Charge"). Enable the module, then hold its bind.
 */
public class KeyChargeModule extends Module {
	private final BooleanSetting releaseOnDisable = new BooleanSetting("Release On Disable", true);

	private boolean forced;

	public KeyChargeModule() {
		super("Key Charge", "Hold the bind to keep using the held item.", ModuleCategory.MISC);
		setHoldBind(true);
		addSettings(this.releaseOnDisable);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null || Mc.mc().options == null || Mc.player() == null) {
			return;
		}
		boolean down = io.duskz.client.core.ModuleManager.isBindDown(getBind());
		if (down) {
			Mc.mc().options.useKey.setPressed(true);
			this.forced = true;
		} else if (this.forced) {
			Mc.mc().options.useKey.setPressed(false);
			this.forced = false;
		}
	}

	@Override
	public void onDisable() {
		if (this.releaseOnDisable.getValue() && this.forced && Mc.mc() != null && Mc.mc().options != null) {
			Mc.mc().options.useKey.setPressed(false);
		}
		this.forced = false;
	}
}
