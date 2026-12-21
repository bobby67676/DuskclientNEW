package io.duskz.client.module.misc;

import net.minecraft.client.MinecraftClient;
import org.lwjgl.glfw.GLFW;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.ClickGuiScreen;

/**
 * The ClickGUI itself. Its settings drive GUI colours/sounds/scrolling.
 * Its keybind (default Right Shift) opens/closes the GUI and is polled by
 * the ModuleManager. Ported from Mochi's ClickGuiModule + the reference GUI's
 * Click GUI settings (scroll speed, dark mode, click sound/volume/pitch).
 */
public class ClickGuiModule extends Module {
	private final NumberSetting scrollSpeed = new NumberSetting("Scroll Speed", 0.2, 3.0, 1.0, 0.1);
	private final BooleanSetting darkMode = new BooleanSetting("Dark Mode", true);
	private final BooleanSetting clickSound = new BooleanSetting("Click Sound", true);
	private final NumberSetting soundVolume = new NumberSetting("Sound Master Volume", 0.0, 2.0, 1.0, 0.05);
	private final NumberSetting clickPitch = new NumberSetting("Click Pitch", 0.5, 2.5, 1.0, 0.05);
	private final BooleanSetting showSearch = new BooleanSetting("Show Search", true);
	private final NumberSetting uiScale = new NumberSetting("UI Scale", 0.75, 1.25, 1.0, 0.05);

	public ClickGuiModule() {
		super("Click GUI", "Opens the DuskZ ClickGUI.", ModuleCategory.MISC);
		setBind(GLFW.GLFW_KEY_RIGHT_SHIFT);
		addSettings(this.scrollSpeed, this.darkMode, this.clickSound, this.soundVolume, this.clickPitch, this.showSearch, this.uiScale);
	}

	public void openGui() {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client != null && client.currentScreen == null) {
			client.setScreen(new ClickGuiScreen());
		}
	}

	public double getScrollSpeed() {
		return this.scrollSpeed.getValue();
	}

	public boolean isDarkMode() {
		return this.darkMode.getValue();
	}

	public boolean isClickSoundEnabled() {
		return this.clickSound.getValue();
	}

	public float getMasterVolume() {
		return this.soundVolume.floatValue();
	}

	public float getClickPitch() {
		return this.clickPitch.floatValue();
	}

	public boolean isSearchShown() {
		return this.showSearch.getValue();
	}

	public float getUiScale() {
		return this.uiScale.floatValue();
	}

	public BooleanSetting getDarkModeSetting() {
		return this.darkMode;
	}
}
