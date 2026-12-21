package io.duskz.client.module.player;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/** Removes the block-breaking delay between blocks. Ported from Mochi NoBreakDelayModule (uses the interaction-manager accessor mixin). */
public class NoBreakDelayModule extends Module {
	public NoBreakDelayModule() {
		super("No Break Delay", "Removes the delay between breaking blocks.", ModuleCategory.PLAYER);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null || Mc.mc().interactionManager == null) {
			return;
		}
		try {
			((io.duskz.client.mixin.InteractionManagerAccessor) (Object) Mc.mc().interactionManager).duskz$setBlockBreakingCooldown(0);
		} catch (Throwable ignored) {
		}
	}
}
