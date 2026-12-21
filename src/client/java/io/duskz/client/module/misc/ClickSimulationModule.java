package io.duskz.client.module.misc;

import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/**
 * Simulates attack/block-use swings while the keys are held (some servers
 * require a swing packet per interaction). Ported from Mochi ClickSimulationModule.
 */
public class ClickSimulationModule extends Module {
	private final BooleanSetting simulateAttacks = new BooleanSetting("Simulate Attacks", true);
	private final BooleanSetting simulateBlockUse = new BooleanSetting("Simulate Block Use", true);

	public ClickSimulationModule() {
		super("Click Simulation", "Simulates swings while holding attack or use.", ModuleCategory.MISC);
		addSettings(this.simulateAttacks, this.simulateBlockUse);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.simulateAttacks.getValue() && Mc.mc().options.attackKey.isPressed()) {
			player.swingHand(Hand.MAIN_HAND);
		}
		if (this.simulateBlockUse.getValue() && Mc.mc().options.useKey.isPressed() && Mc.crosshairBlock() != null) {
			player.swingHand(Hand.MAIN_HAND);
		}
	}
}
