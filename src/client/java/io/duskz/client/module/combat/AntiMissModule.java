package io.duskz.client.module.combat;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;

/**
 * Cancels attacks that would miss (crosshair on air), avoiding the miss
 * penalty. Enforced by the MinecraftClient attack mixin.
 * Ported from Mochi AntiMissModule.
 */
public class AntiMissModule extends Module {
	public AntiMissModule() {
		super("Anti Miss", "Prevents attacks when not looking at a target.", ModuleCategory.COMBAT);
	}
}
