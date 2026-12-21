package io.duskz.client.module.misc;

import net.minecraft.item.AxeItem;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.PickaxeItem;
import net.minecraft.item.SwordItem;
import net.minecraft.screen.slot.SlotActionType;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Keeps a sensible hotbar layout and optionally drops junk. Ported from Mochi InvManagerModule. */
public class InvManagerModule extends Module {
	private final BooleanSetting sortHotbar = new BooleanSetting("Sort Hotbar", true);
	private final BooleanSetting dropJunk = new BooleanSetting("Drop Junk", false);
	private final NumberSetting intervalTicks = new NumberSetting("Interval (ticks)", 10.0, 200.0, 40.0, 5.0);

	public InvManagerModule() {
		super("Inv Manager", "Organizes your hotbar and drops junk items.", ModuleCategory.MISC);
		addSettings(this.sortHotbar, this.dropJunk, this.intervalTicks);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		if (tickCount() % Math.max(1, this.intervalTicks.intValue()) != 0) {
			return;
		}
		if (!Inv.cursorEmpty(player)) {
			return;
		}
		if (this.sortHotbar.getValue()) {
			ensureInHotbar(player, 0, s -> s.getItem() instanceof SwordItem);
			ensureInHotbar(player, 1, s -> s.getItem() instanceof AxeItem);
			ensureInHotbar(player, 2, s -> s.getItem() instanceof PickaxeItem);
			ensureInHotbar(player, 3, s -> s.isOf(Items.TOTEM_OF_UNDYING));
			ensureInHotbar(player, 4, s -> s.isOf(Items.ENDER_PEARL));
			ensureInHotbar(player, 5, Inv::isFood);
		}
		if (this.dropJunk.getValue()) {
			dropJunk(player);
		}
	}

	private void ensureInHotbar(net.minecraft.client.network.ClientPlayerEntity player, int hotbarSlot,
			java.util.function.Predicate<ItemStack> pred) {
		ItemStack current = player.getInventory().getMainStacks().get(hotbarSlot);
		if (!current.isEmpty() && pred.test(current)) {
			return;
		}
		int found = Inv.findInMain(player, pred);
		if (found >= 0 && found != hotbarSlot) {
			Inv.swapMainSlots(player, hotbarSlot, found);
		}
	}

	private void dropJunk(net.minecraft.client.network.ClientPlayerEntity player) {
		var handler = player.currentScreenHandler;
		if (handler == null) {
			return;
		}
		for (int i = 0; i < 36; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty()) {
				continue;
			}
			Item item = s.getItem();
			if (item == Items.DIRT || item == Items.COBBLESTONE || item == Items.GRAVEL
				|| item == Items.ROTTEN_FLESH || item == Items.SPIDER_EYE) {
				// Screen slot for main index i: hotbar 36..44, main 9..35.
				int screenSlot = i < 9 ? 36 + i : 9 + (i - 9);
				handler.clickSlot(screenSlot, 1, SlotActionType.THROW, player);
			}
		}
	}
}
