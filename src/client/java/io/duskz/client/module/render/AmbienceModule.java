package io.duskz.client.module.render;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Client-side time/weather override. Ported from Anubis Atmosphere/TimeChanger.
 * The server still reports real time; this only changes your local sky until resync.
 */
public class AmbienceModule extends Module {
	private final ModeSetting timeMode = new ModeSetting("Time Mode", "Day", "Day", "Night", "Custom", "Off");
	private final NumberSetting time = new NumberSetting("Time", 0.0, 24000.0, 6000.0, 100.0);
	private final ModeSetting weather = new ModeSetting("Weather", "Clear", "Clear", "Rain", "Thunder", "Off");

	public AmbienceModule() {
		super("Ambience", "Overrides client time and weather.", ModuleCategory.RENDER);
		addSettings(this.timeMode, this.time, this.weather);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame() || Mc.world() == null) {
			return;
		}
		if (!this.timeMode.is("Off")) {
			long target = this.timeMode.is("Day") ? 1000L : this.timeMode.is("Night") ? 13000L : (long) this.time.getValue();
			try {
				Mc.world().setTimeOfDay(target);
			} catch (RuntimeException ignored) {
			}
		}
		if (!this.weather.is("Off")) {
			try {
				if (this.weather.is("Clear")) {
					Mc.world().setRainLevel(0.0f);
					Mc.world().setThunderLevel(0.0f);
				} else if (this.weather.is("Rain")) {
					Mc.world().setRainLevel(1.0f);
					Mc.world().setThunderLevel(0.0f);
				} else {
					Mc.world().setRainLevel(1.0f);
					Mc.world().setThunderLevel(1.0f);
				}
			} catch (RuntimeException ignored) {
			}
		}
	}
}
