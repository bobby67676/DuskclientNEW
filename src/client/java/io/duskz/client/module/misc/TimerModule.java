package io.duskz.client.module.misc;

import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Changes the client tick rate (relative to the value captured on enable).
 * Experimental: many servers detect non-standard tick rates.
 * Ported from Mochi TimerModule.
 */
public class TimerModule extends Module {
	private final NumberSetting speed = new NumberSetting("Speed", 0.1, 5.0, 1.5, 0.05);

	private Float originalTickTime;

	public TimerModule() {
		super("Timer", "Changes the client tick rate.", ModuleCategory.MISC);
		addSettings(this.speed);
	}

	private RenderTickCounter.Dynamic dynamicCounter() {
		if (Mc.mc() == null) {
			return null;
		}
		try {
			var counter = Mc.mc().getRenderTickCounter();
			return counter instanceof RenderTickCounter.Dynamic d ? d : null;
		} catch (RuntimeException e) {
			return null;
		}
	}

	@Override
	public void onEnable() {
		var counter = dynamicCounter();
		if (counter != null && this.originalTickTime == null) {
			this.originalTickTime = ((io.duskz.client.mixin.RenderTickCounterAccessor) (Object) counter).duskz$getTickTime();
		}
	}

	@Override
	public void onDisable() {
		var counter = dynamicCounter();
		if (counter != null && this.originalTickTime != null) {
			((io.duskz.client.mixin.RenderTickCounterAccessor) (Object) counter).duskz$setTickTime(this.originalTickTime);
		}
	}

	@Override
	public void onTick() {
		var counter = dynamicCounter();
		if (counter == null || this.originalTickTime == null) {
			return;
		}
		float value = this.originalTickTime / Math.max(0.01f, this.speed.floatValue());
		((io.duskz.client.mixin.RenderTickCounterAccessor) (Object) counter).duskz$setTickTime(value);
	}
}
