package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.StringSetting;
import io.duskz.client.util.Mc;

/**
 * Replaces your username with a nickname in chat messages (ChatHud mixin).
 * Ported from Mochi NickModule.
 */
public class NickModule extends Module {
	private final BooleanSetting nick = new BooleanSetting("Nick", true);
	private final StringSetting nickname = new StringSetting("Nickname", "DuskZUser");

	public NickModule() {
		super("Nick", "Shows a nickname instead of your username in chat.", ModuleCategory.MISC);
		addSettings(this.nick, this.nickname);
	}

	/** Returns the nicked text, or the original if disabled/empty. */
	public String applyNick(String text) {
		if (!isEnabled() || !this.nick.getValue() || text == null || Mc.mc() == null || Mc.mc().getSession() == null) {
			return text;
		}
		String username = Mc.mc().getSession().getUsername();
		String replacement = this.nickname.getValue();
		if (username == null || username.isEmpty() || replacement == null || replacement.isEmpty()) {
			return text;
		}
		return text.replace(username, replacement);
	}
}
