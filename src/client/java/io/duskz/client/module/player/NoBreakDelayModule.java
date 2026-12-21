package io.duskz.client.module.player;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/** Removes the block-breaking delay between blocks. Ported from Mochi NoBreakDelayModule (uses the MinecraftClient accessor mixin). */
public class NoBreakDelayModule extends Module {
	public NoBreakDelayModule() {
		super("No Break Delay", "Removes the delay between breaking blocks.", ModuleCategory.PLAYER);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null) {
			return;
		}
		try {
			((io.duskz.client.mixin.MinecraftClientAccessor) (Object) Mc.mc()).duskz$setBlockBreakingCooldown(0);
		} catch (RuntimeException ignored) {
		}
	}
}
