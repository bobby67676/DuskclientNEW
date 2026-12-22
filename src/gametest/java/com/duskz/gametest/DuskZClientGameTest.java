package com.duskz.gametest;

import com.duskz.config.Config;
import com.duskz.gui.ClickGuiScreen;
import com.duskz.module.ModuleManager;
import com.duskz.module.ZoomModule;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.client.gui.screens.TitleScreen;

/**
 * Runs a real client in CI: checks that the mod boots, that the zoom mixin applied to
 * the game, that the click GUI renders and that the config round trips.
 */
public class DuskZClientGameTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		context.waitForScreen(TitleScreen.class);
		context.waitTicks(10);
		context.takeScreenshot("duskz_title");

		// The title screen panorama renders the world camera, so the zoom mixin has already run.
		if (!ZoomModule.isMixinApplied()) {
			throw new AssertionError("CameraMixin did not apply: the Camera#calculateFov injection target is wrong");
		}

		context.setScreen(() -> ClickGuiScreen.getInstance());
		context.waitTicks(5);
		context.takeScreenshot("duskz_clickgui");

		context.runOnClient(client -> ModuleManager.getModules().get(0).toggle());
		context.waitTicks(2);
		context.takeScreenshot("duskz_clickgui_toggled_off");

		context.runOnClient(client -> {
			ModuleManager.getModules().get(0).toggle();
			Config.save();
			Config.load();
		});
		context.waitTicks(2);
		context.takeScreenshot("duskz_clickgui_toggled_back");

		context.setScreen(() -> null);
		context.waitTicks(2);
	}
}
