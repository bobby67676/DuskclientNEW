package io.duskz.client.module.player;

import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Keeps a totem in the selected hotbar (main-hand) slot. From the reference GUI's Player column. */
public class TotemHandModule extends Module {
	private final NumberSetting checkInterval = new NumberSetting("Check Interval (ticks)", 1.0, 20.0, 4.0, 1.0);

	public TotemHandModule() {
		super("Totem Hand", "Keeps a totem in your main hand.", ModuleCategory.PLAYER);
		addSettings(this.checkInterval);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		if (tickCount() % Math.max(1, this.checkInterval.intValue()) != 0) {
			return;
		}
		int selected = Inv.selectedSlot(player);
		if (player.getInventory().getMainStacks().get(selected).isOf(Items.TOTEM_OF_UNDYING)) {
			return;
		}
		int hotbar = Inv.findInHotbar(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
		if (hotbar >= 0) {
			Inv.selectSlot(player, hotbar);
			return;
		}
		if (!Inv.cursorEmpty(player)) {
			return;
		}
		int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
		if (totem >= 0) {
			Inv.swapMainSlots(player, selected, totem);
		}
	}
}
