package io.duskz.client.module.render;

import net.minecraft.client.world.ClientWorld;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Client-side time/weather override through the client world properties.
 * The server still reports real time; this only changes your local sky
 * until the next time-sync packet. Ported from Anubis Atmosphere/TimeChanger.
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
		ClientWorld.Properties properties;
		try {
			properties = ((io.duskz.client.mixin.ClientWorldAccessor) (Object) Mc.world()).duskz$getProperties();
		} catch (Throwable ignored) {
			return;
		}
		if (properties == null) {
			return;
		}
		if (!this.timeMode.is("Off")) {
			long target = this.timeMode.is("Day") ? 1000L : this.timeMode.is("Night") ? 13000L : (long) this.time.getValue();
			properties.setTimeOfDay(target);
		}
		if (!this.weather.is("Off")) {
			boolean raining = !this.weather.is("Clear");
			try {
				((io.duskz.client.mixin.ClientWorldPropertiesAccessor) (Object) properties).duskz$setRaining(raining);
			} catch (Throwable ignored) {
			}
		}
	}
}
