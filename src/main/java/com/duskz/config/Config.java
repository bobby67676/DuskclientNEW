package com.duskz.config;

import com.duskz.DuskZClient;
import com.duskz.module.Module;
import com.duskz.module.ModuleManager;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;

import java.nio.file.Files;
import java.nio.file.Path;

import net.fabricmc.loader.api.FabricLoader;

/** Reads and writes config/duskz.json so module states survive a restart. */
public final class Config {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();

	private Config() {
	}

	private static Path path() {
		return FabricLoader.getInstance().getConfigDir().resolve("duskz.json");
	}

	public static void load() {
		Path path = path();

		if (!Files.isRegularFile(path)) {
			return;
		}

		try {
			JsonObject root = JsonParser.parseString(Files.readString(path)).getAsJsonObject();
			JsonObject modules = root.has("modules") && root.get("modules").isJsonObject()
					? root.getAsJsonObject("modules")
					: new JsonObject();

			for (Module module : ModuleManager.getModules()) {
				JsonElement entry = modules.get(module.getName());

				if (entry != null && entry.isJsonObject()) {
					JsonElement enabled = entry.getAsJsonObject().get("enabled");

					if (enabled != null) {
						module.setEnabled(enabled.getAsBoolean());
					}
				}
			}
		} catch (Exception exception) {
			DuskZClient.LOGGER.warn("Could not read the DuskZ config, using defaults", exception);
		}
	}

	public static void save() {
		try {
			JsonObject root = new JsonObject();
			JsonObject modules = new JsonObject();

			for (Module module : ModuleManager.getModules()) {
				JsonObject entry = new JsonObject();
				entry.addProperty("enabled", module.isEnabled());
				modules.add(module.getName(), entry);
			}

			root.addProperty("version", DuskZClient.VERSION);
			root.add("modules", modules);

			Path path = path();
			Files.createDirectories(path.getParent());
			Files.writeString(path, GSON.toJson(root));
		} catch (Exception exception) {
			DuskZClient.LOGGER.warn("Could not save the DuskZ config", exception);
		}
	}
}
