package io.duskz.client.module.misc;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.Notifications;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/** Disables everything, optionally wipes the config and deletes the mod jar. Ported from Mochi SelfDestructModule. */
public class SelfDestructModule extends Module {
	private final BooleanSetting wipeConfig = new BooleanSetting("Wipe Config", true);
	private final BooleanSetting deleteJar = new BooleanSetting("Delete Jar", false);

	public SelfDestructModule() {
		super("Self Destruct", "Disables all modules and removes traces of DuskZ.", ModuleCategory.MISC);
		setActivation(true);
		addSettings(this.wipeConfig, this.deleteJar);
	}

	@Override
	public void onActivate() {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager != null) {
			for (Module module : manager.getModules()) {
				if (module != this && module.isEnabled()) {
					module.setEnabled(false);
				}
			}
		}
		if (this.wipeConfig.getValue() && manager != null && manager.getConfig() != null) {
			try {
				Path file = manager.getConfig().getFile();
				if (file != null && Files.exists(file)) {
					Files.delete(file);
				}
			} catch (Exception ignored) {
			}
		}
		if (this.deleteJar.getValue()) {
			try {
				java.net.URL location = SelfDestructModule.class.getProtectionDomain().getCodeSource().getLocation();
				File jar = new File(location.toURI());
				if (jar.isFile()) {
					jar.deleteOnExit();
					Files.delete(jar.toPath());
				}
			} catch (Exception ignored) {
			}
		}
		Notifications.push("Self Destruct", "DuskZ modules disabled" + (this.wipeConfig.getValue() ? ", config wiped" : ""));
	}
}
