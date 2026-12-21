package io.duskz.client.module.misc;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.Notifications;

/** Panic key: instantly disables every other module. Ported from Mochi PanicModule. */
public class PanicModule extends Module {
	public PanicModule() {
		super("Panic", "Disables all modules instantly.", ModuleCategory.MISC);
		setActivation(true);
	}

	@Override
	public void onActivate() {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		int disabled = 0;
		for (Module module : manager.getModules()) {
			if (module != this && module.isEnabled()) {
				module.setEnabled(false);
				disabled++;
			}
		}
		Notifications.push("Panic", disabled + " module" + (disabled == 1 ? "" : "s") + " disabled");
	}
}
