package io.duskz.client.module.player;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.EquippableComponent;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Swaps chestplate <-> elytra on bind press. From the reference GUI's Player column (also in Anubis). */
public class ElytraSwapModule extends Module {
	public ElytraSwapModule() {
		super("Elytra Swap", "Swaps your elytra with your chestplate.", ModuleCategory.PLAYER);
		setActivation(true);
	}

	@Override
	public void onActivate() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		if (player == null || !Inv.cursorEmpty(player)) {
			return;
		}
		var chest = player.getEquippedStack(EquipmentSlot.CHEST);
		boolean wearingElytra = chest.isOf(Items.ELYTRA);
		int target = -1;
		if (wearingElytra) {
			// Find an equippable chestplate-style item in the inventory.
			for (int i = 0; i < 36; i++) {
				var s = player.getInventory().getMainStacks().get(i);
				if (s.isEmpty()) {
					continue;
				}
				EquippableComponent eq = s.get(DataComponentTypes.EQUIPPABLE);
				if (eq != null && eq.getSlot() == EquipmentSlot.CHEST) {
					target = i;
					break;
				}
			}
		} else {
			target = Inv.findInMain(player, s -> s.isOf(Items.ELYTRA));
		}
		if (target >= 0) {
			Inv.swapScreenSlots(player, Inv.CHESTPLATE_SCREEN_SLOT, Inv.screenSlotForMain(target));
		}
	}
}
