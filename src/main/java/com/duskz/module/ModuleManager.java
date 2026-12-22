package com.duskz.module;

import com.duskz.module.hud.CoordinatesModule;
import com.duskz.module.hud.FpsModule;
import com.duskz.module.hud.HeldItemModule;
import com.duskz.module.hud.KeystrokesModule;
import com.duskz.module.hud.StatusModule;
import com.duskz.module.hud.WatermarkModule;

import java.util.ArrayList;
import java.util.List;

/** Holds every module and drives their ticks. */
public final class ModuleManager {
	private static final List<Module> MODULES = new ArrayList<>();
	private static final List<HudModule> HUD_MODULES = new ArrayList<>();

	private ModuleManager() {
	}

	public static void init() {
		MODULES.clear();
		HUD_MODULES.clear();

		register(new WatermarkModule());
		register(new FpsModule());
		register(new CoordinatesModule());
		register(new StatusModule());
		register(new HeldItemModule());
		register(new KeystrokesModule());
		register(new ZoomModule());
	}

	private static void register(Module module) {
		MODULES.add(module);

		if (module instanceof HudModule hudModule) {
			HUD_MODULES.add(hudModule);
		}
	}

	public static List<Module> getModules() {
		return MODULES;
	}

	public static List<HudModule> getHudModules(Anchor anchor) {
		List<HudModule> result = new ArrayList<>();

		for (HudModule module : HUD_MODULES) {
			if (module.getAnchor() == anchor) {
				result.add(module);
			}
		}

		return result;
	}

	public static void tick() {
		for (Module module : MODULES) {
			if (module.isEnabled()) {
				module.tick();
			}
		}
	}

	public static <T extends Module> T get(Class<T> type) {
		for (Module module : MODULES) {
			if (type.isInstance(module)) {
				return type.cast(module);
			}
		}

		return null;
	}

	public static void setAllEnabled(boolean enabled) {
		for (Module module : MODULES) {
			module.setEnabled(enabled);
		}
	}
}
