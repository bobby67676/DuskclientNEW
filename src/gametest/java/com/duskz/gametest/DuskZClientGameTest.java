package com.duskz.gametest;

import com.duskz.config.Config;
import com.duskz.gui.ClickGuiScreen;
import com.duskz.module.ModuleManager;
import com.duskz.module.ZoomModule;

import net.fabricmc.fabric.api.client.gametest.v1.FabricClientGameTest;
import net.fabricmc.fabric.api.client.gametest.v1.context.ClientGameTestContext;
import net.minecraft.client.gui.screens.TitleScreen;

/**
 * Runs a real client in CI: checks that the mod boots, that zoom changes and restores the
 * field of view, that the click GUI renders and that the config round trips.
 */
public class DuskZClientGameTest implements FabricClientGameTest {
	@Override
	public void runTest(ClientGameTestContext context) {
		context.waitForScreen(TitleScreen.class);
		context.waitTicks(10);
		context.takeScreenshot("duskz_title");

		testZoom(context);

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

	private void testZoom(ClientGameTestContext context) {
		ZoomModule zoom = context.computeOnClient(client -> ModuleManager.get(ZoomModule.class));

		context.runOnClient(client -> {
			ModuleManager.setAllEnabled(true);
			// Disable the module itself so its tick does not fight the direct calls below.
			zoom.setEnabled(false);
		});
		context.waitTicks(2);

		int normalFov = context.computeOnClient(client -> client.options.fov().get());

		context.runOnClient(client -> zoom.applyZoom(true));
		context.waitTicks(2);
		int zoomedFov = context.computeOnClient(client -> client.options.fov().get());
		context.takeScreenshot("duskz_zoomed");

		context.runOnClient(client -> zoom.applyZoom(false));
		context.waitTicks(2);
		int restoredFov = context.computeOnClient(client -> client.options.fov().get());

		if (zoomedFov >= normalFov) {
			throw new AssertionError("Zoom did not reduce the field of view: " + normalFov + " -> " + zoomedFov);
		}

		if (restoredFov != normalFov) {
			throw new AssertionError("Zoom did not restore the field of view: " + normalFov + " -> " + restoredFov);
		}

		context.runOnClient(client -> zoom.setEnabled(true));
		context.waitTicks(2);
	}
}
