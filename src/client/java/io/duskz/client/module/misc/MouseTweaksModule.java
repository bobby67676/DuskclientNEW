package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;

/**
 * Inventory mouse tweaks, applied by the HandledScreen mixin:
 * right-click picks up a whole stack, and left-click-drag shortcuts.
 * Ported from Mochi MouseTweaksModule.
 */
public class MouseTweaksModule extends Module {
	private final BooleanSetting rmbTweak = new BooleanSetting("RMB Tweak", true);
	private final BooleanSetting lmbWithItem = new BooleanSetting("LMB Tweak With Item", true);
	private final BooleanSetting lmbWithoutItem = new BooleanSetting("LMB Tweak Without Item", true);

	public MouseTweaksModule() {
		super("Mouse Tweaks", "Right-click pick up whole stacks in inventories.", ModuleCategory.MISC);
		addSettings(this.rmbTweak, this.lmbWithItem, this.lmbWithoutItem);
	}

	public boolean isRmbTweak() {
		return isEnabled() && this.rmbTweak.getValue();
	}

	public boolean isLmbWithItem() {
		return isEnabled() && this.lmbWithItem.getValue();
	}

	public boolean isLmbWithoutItem() {
		return isEnabled() && this.lmbWithoutItem.getValue();
	}
}
