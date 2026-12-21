package io.duskz.client.module.player;

import java.util.LinkedHashMap;
import java.util.Map;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Refills your hotbar slots (minecarts, pots, totems...) from the main
 * inventory based on the pattern observed while enabled.
 * Ported from Mochi AutoCartRefillModule / PotRefillModule.
 */
public class AutoCartRefillModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Auto", "Auto", "Manual");
	private final NumberSetting checkInterval = new NumberSetting("Check Interval (ticks)", 5.0, 200.0, 20.0, 1.0);

	private final Map<Integer, Item> pattern = new LinkedHashMap<>();

	public AutoCartRefillModule() {
		super("Auto Cart Refill", "Refills hotbar items like minecarts from your inventory.", ModuleCategory.PLAYER);
		addSettings(this.mode, this.checkInterval);
	}

	@Override
	public void onEnable() {
		this.pattern.clear();
		observe();
	}

	@Override
	public void onDisable() {
		this.pattern.clear();
	}

	private void observe() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (!s.isEmpty()) {
				this.pattern.put(i, s.getItem());
			}
		}
	}

	@Override
	public void onTick() {
		if (!Mc.inGame() || !this.mode.is("Auto")) {
			return;
		}
		var player = Mc.player();
		observe();
		if (tickCount() % Math.max(1, this.checkInterval.intValue()) != 0) {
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
			for (int i = 9; i < 36; i++) {
				ItemStack s = player.getInventory().getMainStacks().get(i);
				if (!s.isEmpty() && s.isOf(wanted)) {
					Inv.swapMainSlots(player, slot, i);
					break;
				}
			}
		}
	}
}
