package io.duskz.client.module.player;

import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Keeps a totem in the offhand (or a chosen hotbar slot).
 * Ported from Mochi AutoTotemModule; the reference GUI's "Totem Offhand" is
 * this module's Offhand mode and "Totem Hand" is TotemHandModule.
 */
public class AutoTotemModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Offhand", "Offhand", "Hotbar Slot");
	private final NumberSetting hotbarSlot = new NumberSetting("Hotbar Slot", 1.0, 9.0, 9.0, 1.0);
	private final NumberSetting checkInterval = new NumberSetting("Check Interval (ticks)", 1.0, 20.0, 4.0, 1.0);

	public AutoTotemModule() {
		super("Auto Totem", "Keeps a totem in your offhand or a chosen hotbar slot.", ModuleCategory.PLAYER);
		addSettings(this.mode, this.hotbarSlot, this.checkInterval);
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
		if (!Inv.cursorEmpty(player)) {
			return;
		}
		if (this.mode.is("Offhand")) {
			if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
				return;
			}
			int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
			if (totem >= 0) {
				Inv.swapScreenSlots(player, Inv.OFFHAND_SCREEN_SLOT, Inv.screenSlotForMain(totem));
			}
		} else {
			int slot = this.hotbarSlot.intValue() - 1;
			if (player.getInventory().getMainStacks().get(slot).isOf(Items.TOTEM_OF_UNDYING)) {
				return;
			}
			int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
			if (totem >= 0 && totem != slot) {
				Inv.swapMainSlots(player, slot, totem);
			}
		}
	}
}
