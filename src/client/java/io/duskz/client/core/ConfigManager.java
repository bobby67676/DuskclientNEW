package io.duskz.client.core;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashSet;
import java.util.Locale;
import java.util.Set;
import net.fabricmc.loader.api.FabricLoader;
import io.duskz.client.core.setting.Setting;
import io.duskz.client.util.Mc;

/**
 * Persists module state (enabled/bind/settings), friends and main-menu
 * preferences to {@code config/duskz/config.json}. Loading is defensive:
 * missing or malformed entries fall back to defaults instead of crashing.
 */
public final class ConfigManager {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().disableHtmlEscaping().create();

	// Main-menu preferences (edited from the Customize screen).
	public int menuBackground = 0;
	public boolean menuClock = true;
	public boolean menuPaperdoll = true;
	public boolean menuBob = true;
	public int menuAccent = 0; // 0 = purple/cyan, 1 = purple, 2 = cyan

	private Path file;
	private boolean dirty;
	private long lastSaveMs;
	private boolean loaded;

	public void init() {
		this.file = FabricLoader.getInstance().getConfigDir().resolve("duskz").resolve("config.json");
		load();
	}

	public Path getFile() {
		return this.file;
	}

	public boolean isLoaded() {
		return this.loaded;
	}

	public void markDirty() {
		this.dirty = true;
	}

	/** Called every client tick; saves at most once per ~800ms when dirty. */
	public void tick() {
		if (!this.dirty || this.file == null) {
			return;
		}
		long now = System.currentTimeMillis();
		if (now - this.lastSaveMs < 800) {
			return;
		}
		save();
	}

	public void saveNow() {
		save();
	}

	public void save() {
		if (this.file == null || ModuleManager.getInstance() == null) {
			return;
		}
		try {
			JsonObject root = new JsonObject();
			root.addProperty("version", 1);
			root.addProperty("client", "DuskZ Client v0.4.0");

			JsonObject modules = new JsonObject();
			for (Module module : ModuleManager.getInstance().getModules()) {
				JsonObject entry = new JsonObject();
				entry.addProperty("enabled", module.isEnabled());
				entry.addProperty("bind", module.getBind());
				JsonObject settings = new JsonObject();
				for (Setting setting : module.getSettings()) {
					Object v = setting.serialize();
					if (v instanceof Boolean b) {
						settings.addProperty(setting.getName(), b);
					} else if (v instanceof Number n) {
						settings.addProperty(setting.getName(), n);
					} else if (v instanceof String s) {
						settings.addProperty(setting.getName(), s);
					}
				}
				entry.add("settings", settings);
				modules.add(module.getName(), entry);
			}
			root.add("modules", modules);

			JsonArray friends = new JsonArray();
			for (String f : ModuleManager.getInstance().getFriends()) {
				friends.add(f);
			}
			root.add("friends", friends);

			JsonObject menu = new JsonObject();
			menu.addProperty("background", this.menuBackground);
			menu.addProperty("clock", this.menuClock);
			menu.addProperty("paperdoll", this.menuPaperdoll);
			menu.addProperty("bob", this.menuBob);
			menu.addProperty("accent", this.menuAccent);
			root.add("menu", menu);

			Files.createDirectories(this.file.getParent());
			Files.writeString(this.file, GSON.toJson(root), StandardCharsets.UTF_8);
			this.dirty = false;
			this.lastSaveMs = System.currentTimeMillis();
		} catch (IOException | RuntimeException e) {
			// Never crash the game over a config write failure.
		}
	}

	public void load() {
		if (this.file == null) {
			return;
		}
		try {
			if (!Files.exists(this.file)) {
				this.loaded = true;
				return;
			}
			String text = Files.readString(this.file, StandardCharsets.UTF_8);
			JsonElement parsed = JsonParser.parseString(text);
			if (parsed == null || !parsed.isJsonObject()) {
				this.loaded = true;
				return;
			}
			JsonObject root = parsed.getAsJsonObject();
			ModuleManager manager = ModuleManager.getInstance();

			if (root.has("modules") && root.get("modules").isJsonObject() && manager != null) {
				manager.setLoading(true);
				try {
					JsonObject modules = root.getAsJsonObject("modules");
					for (Module module : manager.getModules()) {
						if (!modules.has(module.getName())) {
							continue;
						}
						JsonElement el = modules.get(module.getName());
						if (!el.isJsonObject()) {
							continue;
						}
						JsonObject entry = el.getAsJsonObject();
						if (entry.has("bind")) {
							try {
								module.setBind(entry.get("bind").getAsInt());
							} catch (RuntimeException ignored) {
							}
						}
						if (entry.has("settings") && entry.get("settings").isJsonObject()) {
							JsonObject settings = entry.getAsJsonObject("settings");
							for (Setting setting : module.getSettings()) {
								if (!settings.has(setting.getName())) {
									continue;
								}
								JsonElement v = settings.get(setting.getName());
								try {
									if (v.isJsonPrimitive()) {
										Object raw = v.getAsJsonPrimitive().isString()
											? v.getAsString()
											: v.getAsJsonPrimitive().isBoolean() ? v.getAsBoolean() : v.getAsDouble();
										setting.deserialize(raw);
									}
								} catch (RuntimeException ignored) {
								}
							}
						}
						if (entry.has("enabled") && entry.get("enabled").isJsonPrimitive()) {
							try {
								module.setEnabledSilently(entry.get("enabled").getAsBoolean());
							} catch (RuntimeException ignored) {
							}
						}
					}
				} finally {
					manager.setLoading(false);
				}
			}

			if (root.has("friends") && root.get("friends").isJsonArray() && manager != null) {
				Set<String> friends = new HashSet<>();
				for (JsonElement f : root.getAsJsonArray("friends")) {
					if (f.isJsonPrimitive() && f.getAsJsonPrimitive().isString()) {
						String name = f.getAsString();
						if (!name.isEmpty()) {
							friends.add(name.toLowerCase(Locale.ROOT));
						}
					}
				}
				manager.setFriends(friends);
			}

			if (root.has("menu") && root.get("menu").isJsonObject()) {
				JsonObject menu = root.getAsJsonObject("menu");
				try {
					if (menu.has("background")) {
						this.menuBackground = Math.floorMod(menu.get("background").getAsInt(), 3);
					}
					if (menu.has("clock")) {
						this.menuClock = menu.get("clock").getAsBoolean();
					}
					if (menu.has("paperdoll")) {
						this.menuPaperdoll = menu.get("paperdoll").getAsBoolean();
					}
					if (menu.has("bob")) {
						this.menuBob = menu.get("bob").getAsBoolean();
					}
					if (menu.has("accent")) {
						this.menuAccent = Math.floorMod(menu.get("accent").getAsInt(), 3);
					}
				} catch (RuntimeException ignored) {
				}
			}
			this.loaded = true;
		} catch (IOException | RuntimeException e) {
			this.loaded = true;
		}
	}

	public void resetToDefaults() {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager != null) {
			manager.setLoading(true);
			try {
				for (Module module : manager.getModules()) {
					// Re-applying defaults is destructive; simplest safe reset is
					// to disable everything and clear binds, then save.
					module.setBind(-1);
					if (module.isEnabled()) {
						module.setEnabledSilently(false);
					}
				}
			} finally {
				manager.setLoading(false);
			}
		}
		this.menuBackground = 0;
		this.menuClock = true;
		this.menuPaperdoll = true;
		this.menuBob = true;
		this.menuAccent = 0;
		save();
		if (Mc.player() != null) {
			Mc.sendMessage("[DuskZ] Config reset. Restart the game for default settings.");
		}
	}
}
