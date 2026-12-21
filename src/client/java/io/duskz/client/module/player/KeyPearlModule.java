package io.duskz.client.module.player;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Throws an ender pearl from your inventory on activation. Ported from Mochi KeyPearlModule. */
public class KeyPearlModule extends Module {
	private final BooleanSetting randomization = new BooleanSetting("Randomization", false);
	private final NumberSetting minDelayMs = new NumberSetting("Min Delay (ms)", 0.0, 1000.0, 0.0, 5.0);
	private final NumberSetting maxDelayMs = new NumberSetting("Max Delay (ms)", 0.0, 2000.0, 120.0, 5.0);

	private int savedSlot = -1;
	private long throwAt = -1;
	private int pendingSlot = -1;

	public KeyPearlModule() {
		super("Key Pearl", "Throws a pearl on key press.", ModuleCategory.PLAYER);
		setActivation(true);
		addSettings(this.randomization, this.minDelayMs, this.maxDelayMs);
	}

	@Override
	public void onActivate() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		List<Integer> slots = new ArrayList<>();
		for (int i = 0; i < 36; i++) {
			if (player.getInventory().getMainStacks().get(i).isOf(Items.ENDER_PEARL)) {
				slots.add(i);
			}
		}
		if (slots.isEmpty()) {
			return;
		}
		int chosen = this.randomization.getValue()
			? slots.get(ThreadLocalRandom.current().nextInt(slots.size()))
			: slots.get(0);
		this.pendingSlot = chosen;
		this.savedSlot = Inv.selectedSlot(player);
		double delay = 0.0;
		if (this.randomization.getValue()) {
			double min = this.minDelayMs.getValue();
			double max = Math.max(min, this.maxDelayMs.getValue());
			delay = ThreadLocalRandom.current().nextDouble(min, max + 1.0);
		}
		this.throwAt = System.currentTimeMillis() + (long) delay;
	}

	@Override
	public void onTick() {
		if (this.throwAt < 0 || System.currentTimeMillis() < this.throwAt) {
			return;
		}
		this.throwAt = -1;
		var player = Mc.player();
		if (player == null || this.pendingSlot < 0) {
			return;
		}
		if (this.pendingSlot < 9) {
			Inv.selectSlot(player, this.pendingSlot);
			Inv.useItem(player, Hand.MAIN_HAND);
			Inv.selectSlot(player, this.savedSlot);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), this.pendingSlot);
			Inv.useItem(player, Hand.MAIN_HAND);
			Inv.swapMainSlots(player, Inv.selectedSlot(player), this.pendingSlot);
		}
		this.pendingSlot = -1;
		this.savedSlot = -1;
	}
}
