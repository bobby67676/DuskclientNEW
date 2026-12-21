package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.core.setting.StringSetting;
import io.duskz.client.util.Mc;

/**
 * Sends a configured command when a chat trigger phrase appears (e.g. to
 * queue the next game). Ported from Mochi AutoPlayModule.
 */
public class AutoPlayModule extends Module {
	private final StringSetting command = new StringSetting("Command", "/play");
	private final StringSetting trigger = new StringSetting("Trigger Text", "game over");
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 100.0, 20.0, 1.0);

	private static volatile boolean pendingTrigger;
	private long triggerTick = -1;

	public AutoPlayModule() {
		super("Auto Play", "Runs a command when a chat trigger appears.", ModuleCategory.MISC);
		addSettings(this.command, this.trigger, this.delayTicks);
	}

	/** Called from the ChatHud mixin for every chat message. */
	public static void onChatMessage(String text) {
		AutoPlayModule module = io.duskz.client.core.ModuleManager.getInstance() == null
			? null : io.duskz.client.core.ModuleManager.getInstance().get(AutoPlayModule.class);
		if (module == null || !module.isEnabled()) {
			return;
		}
		String needle = module.trigger.getValue();
		if (needle != null && !needle.isEmpty() && text != null
			&& text.toLowerCase(java.util.Locale.ROOT).contains(needle.toLowerCase(java.util.Locale.ROOT))) {
			pendingTrigger = true;
			module.triggerTick = module.tickCount() + module.delayTicks.intValue();
		}
	}

	@Override
	public void onTick() {
		if (!pendingTrigger || this.triggerTick < 0) {
			return;
		}
		if (tickCount() >= this.triggerTick) {
			pendingTrigger = false;
			this.triggerTick = -1;
			if (Mc.inGame() && Mc.mc().getNetworkHandler() != null) {
				String cmd = this.command.getValue();
				if (cmd != null && !cmd.isEmpty()) {
					Mc.mc().getNetworkHandler().sendChatCommand(cmd.startsWith("/") ? cmd.substring(1) : cmd);
				}
			}
		}
	}
}
