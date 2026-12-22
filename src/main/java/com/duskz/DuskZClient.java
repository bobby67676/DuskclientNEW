package com.duskz;

import com.duskz.config.Config;
import com.duskz.gui.ClickGuiScreen;
import com.duskz.hud.HudOverlay;
import com.duskz.module.ModuleManager;
import com.mojang.blaze3d.platform.InputConstants;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.minecraft.client.KeyMapping;
import net.minecraft.resources.Identifier;

import org.lwjgl.glfw.GLFW;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Entrypoint of the DuskZ Client. Registers the modules, the HUD overlay and the keybinds.
 */
public class DuskZClient implements ClientModInitializer {
	public static final String MOD_ID = "duskz";
	public static final String VERSION = "1.0.0";
	public static final Logger LOGGER = LoggerFactory.getLogger("DuskZ");

	private static KeyMapping menuKey;
	private static KeyMapping zoomKey;

	@Override
	public void onInitializeClient() {
		ModuleManager.init();
		Config.load();

		KeyMapping.Category category = KeyMapping.Category.register(id("duskz"));
		menuKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.duskz.menu", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_RIGHT_SHIFT, category));
		zoomKey = KeyBindingHelper.registerKeyBinding(new KeyMapping("key.duskz.zoom", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_C, category));

		HudElementRegistry.addLast(id("hud"), new HudOverlay());

		ClientTickEvents.END_CLIENT_TICK.register(client -> {
			while (menuKey.consumeClick()) {
				client.setScreen(ClickGuiScreen.getInstance());
			}

			ModuleManager.tick();
		});

		LOGGER.info("DuskZ Client {} loaded", VERSION);
	}

	public static KeyMapping getZoomKey() {
		return zoomKey;
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}
