package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;

/** Master toggle for toast notifications (module toggles, alerts). */
public class NotificationsModule extends Module {
	private final NumberSetting durationSeconds = new NumberSetting("Duration (s)", 0.5, 10.0, 2.6, 0.1);

	public NotificationsModule() {
		super("Notifications", "Shows toggle/alert notifications.", ModuleCategory.MISC);
		addSettings(this.durationSeconds);
	}

	public NumberSetting getDurationSetting() {
		return this.durationSeconds;
	}
}
