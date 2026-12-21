package io.duskz.client.module.player;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Refills hotbar potion/totem slots from the main inventory, based on the
 * hotbar pattern observed while enabled. Ported from Mochi PotRefillModule.
 */
public class PotRefillModule extends Module {
	private final BooleanSetting autoRefill = new BooleanSetting("Auto Refill", true);
	private final BooleanSetting restoreTotems = new BooleanSetting("Restore Totems", true);
	private final NumberSetting checkInterval = new NumberSetting("Check Interval (ticks)", 5.0, 100.0, 20.0, 1.0);

	private final Map<Integer, Item> pattern = new HashMap<>();

	public PotRefillModule() {
		super("Pot Refill", "Refills potions and totems into your imported hotbar pattern.", ModuleCategory.PLAYER);
		addSettings(this.autoRefill, this.restoreTotems, this.checkInterval);
	}

	@Override
	public void onEnable() {
		this.pattern.clear();
		observePattern();
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		observePattern();
		if (!this.autoRefill.getValue() || tickCount() % Math.max(1, this.checkInterval.intValue()) != 0) {
			return;
		}
		if (!Inv.cursorEmpty(player)) {
			return;
		}
		for (Map.Entry<Integer, Item> entry : this.pattern.entrySet()) {
			int slot = entry.getKey();
			Item wanted = entry.getValue();
			ItemStack current = player.getInventory().getMainStacks().get(slot);
			if (!current.isEmpty() && current.isOf(wanted)) {
				continue;
			}
			// Find the wanted item in the main inventory (9-35) and swap it in.
			for (int i = 9; i < 36; i++) {
				ItemStack s = player.getInventory().getMainStacks().get(i);
				if (!s.isEmpty() && s.isOf(wanted)) {
					Inv.swapMainSlots(player, slot, i);
					break;
				}
			}
		}
	}

	private void observePattern() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty()) {
				continue;
			}
			Item item = s.getItem();
			boolean isPot = item == Items.POTION || item == Items.SPLASH_POTION || item == Items.LINGERING_POTION;
			boolean isTotem = item == Items.TOTEM_OF_UNDYING && this.restoreTotems.getValue();
			if (isPot || isTotem) {
				this.pattern.put(i, item);
			}
		}
	}
}
