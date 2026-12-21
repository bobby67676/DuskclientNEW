package io.duskz.client.module.misc;

import net.minecraft.enchantment.Enchantment;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Throws XP bottles at a damaged Mending item until it is repaired. Ported from Mochi AutoMendModule. */
public class AutoMendModule extends Module {
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 20.0, 2.0, 1.0);
	private final NumberSetting lookDownPitch = new NumberSetting("Look Down Pitch", 60.0, 90.0, 83.0, 1.0);

	private float savedPitch;
	private boolean pitched;

	public AutoMendModule() {
		super("Auto Mend", "Repairs mending gear with XP bottles.", ModuleCategory.MISC);
		addSettings(this.delayTicks, this.lookDownPitch);
	}

	@Override
	public void onDisable() {
		restorePitch();
	}

	static boolean hasMending(ItemStack stack) {
		try {
			for (var entry : stack.getEnchantments().getEnchantmentEntries()) {
				RegistryEntry<Enchantment> enchantment = entry.getKey();
				if (enchantment.getKey().map(k -> k.getValue().getPath().equals("mending")).orElse(false)) {
					return true;
				}
			}
		} catch (RuntimeException ignored) {
		}
		return false;
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		ItemStack main = player.getMainHandStack();
		ItemStack off = player.getOffHandStack();
		boolean needsMend = (main.isDamageable() && hasMending(main) && main.getDamage() > 0)
			|| (off.isDamageable() && hasMending(off) && off.getDamage() > 0);
		if (!needsMend) {
			restorePitch();
			return;
		}
		if (this.delayTicks.getValue() > 0 && tickCount() % (this.delayTicks.intValue() + 1) != 0) {
			return;
		}
		// Prefer XP bottles already in hand.
		if (main.isOf(Items.EXPERIENCE_BOTTLE)) {
			throwBottle(player, Hand.MAIN_HAND);
			return;
		}
		if (off.isOf(Items.EXPERIENCE_BOTTLE)) {
			throwBottle(player, Hand.OFF_HAND);
			return;
		}
		// Otherwise equip one into the hand not holding the mending item.
		int xp = Inv.findInMain(player, s -> s.isOf(Items.EXPERIENCE_BOTTLE));
		if (xp < 0 || !Inv.cursorEmpty(player)) {
			return;
		}
		boolean mainIsTarget = main.isDamageable() && hasMending(main) && main.getDamage() > 0;
		if (mainIsTarget) {
			Inv.swapScreenSlots(player, Inv.OFFHAND_SCREEN_SLOT, Inv.screenSlotForMain(xp));
			throwBottle(player, Hand.OFF_HAND);
		} else {
			Inv.swapScreenSlots(player, Inv.screenSlotForMain(Inv.selectedSlot(player)), Inv.screenSlotForMain(xp));
			throwBottle(player, Hand.MAIN_HAND);
		}
	}

	private void throwBottle(net.minecraft.client.network.ClientPlayerEntity player, Hand hand) {
		if (!this.pitched) {
			this.savedPitch = player.getPitch();
			player.setPitch(this.lookDownPitch.floatValue());
			this.pitched = true;
		}
		Inv.useItem(player, hand);
	}

	private void restorePitch() {
		if (this.pitched && Mc.player() != null) {
			Mc.player().setPitch(this.savedPitch);
		}
		this.pitched = false;
	}
}
