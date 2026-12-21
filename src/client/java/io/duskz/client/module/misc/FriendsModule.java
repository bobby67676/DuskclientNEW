package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;

/**
 * Friend list (managed with /duskz friend add|remove). Aim Assist, TriggerBot
 * and ESP skip friends when "Ignore Friends" is on. Ported from Mochi FriendsModule.
 */
public class FriendsModule extends Module {
	private final BooleanSetting ignoreFriends = new BooleanSetting("Ignore Friends", true);

	public FriendsModule() {
		super("Friends", "Players on your friend list are ignored by combat/render modules.", ModuleCategory.MISC);
		addSettings(this.ignoreFriends);
	}

	public boolean shouldIgnoreFriends() {
		return this.ignoreFriends.getValue();
	}
}
