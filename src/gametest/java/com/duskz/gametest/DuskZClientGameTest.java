package com.duskz.gametest;

import com.duskz.gui.ClickGuiScreen;
import com.duskz.module.ModuleManager;
import com.duskz.module.ZoomModule;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.fabricmc.fabric.api.client.gametest.v1.context.TestSingleplayerContext;
import net.minecraft.client.gui.screens.TitleScreen;

/**
 * Starts a real client, loads a world and opens the click GUI so CI catches crashes
 * in the HUD, the GUI and the mixins.
 */
public class DuskZClientGameTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		context.waitForScreen(TitleScreen.class);

		// Software rendering on CI is slow: keep the frame rate and the render distance low
		// so the integrated server actually gets CPU time while the world generates.
		context.getInput().resizeWindow(854, 480);
		context.runOnClient(client -> {
			client.options.framerateLimit().set(30);
			client.options.enableVsync().set(false);
			client.options.renderDistance().set(4);
			client.options.simulationDistance().set(4);
			ModuleManager.setAllEnabled(true);
		});
		context.waitTicks(5);

		try (TestSingleplayerContext singleplayer = context.worldBuilder().create()) {
			singleplayer.getClientWorld().waitForChunksRender();
			context.waitTicks(40);
			context.takeScreenshot("duskz_hud");
		}

		if (!ZoomModule.isMixinApplied()) {
			throw new AssertionError("CameraMixin did not apply: check the Camera#calculateFov injection target");
		}

		context.setScreen(() -> ClickGuiScreen.getInstance());
		context.waitTicks(5);
		context.takeScreenshot("duskz_clickgui");

		context.runOnClient(client -> {
			ModuleManager.getModules().get(0).toggle();
			ModuleManager.getModules().get(0).toggle();
		});
		context.waitTicks(2);
		context.takeScreenshot("duskz_clickgui_toggled");
	}
}
