package io.duskz.client.module.combat;

import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Briefly swaps your shield into your main hand and blocks when you hold the
 * use key with a sword equipped. Ported from Mochi RightClickShieldModule.
 */
public class RightClickShieldModule extends Module {
	private final ModeSetting weaponType = new ModeSetting("Weapon Type", "Sword", "Sword", "Axe", "Both");
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 1.0, 20.0, 5.0, 1.0);

	private int blockTicksLeft;
	private boolean swapped;
	private boolean wasUseDown;

	public RightClickShieldModule() {
		super("Right Click Shield", "Blocks with your shield while holding use with a sword.", ModuleCategory.COMBAT);
		addSettings(this.weaponType, this.delayTicks);
	}

	@Override
	public void onDisable() {
		this.blockTicksLeft = 0;
		this.swapped = false;
		this.wasUseDown = false;
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		boolean useDown = Mc.mc().options.useKey.isPressed();
		if (this.blockTicksLeft > 0) {
			this.blockTicksLeft--;
			if (this.blockTicksLeft == 0 && this.swapped) {
				swapBack();
			}
			this.wasUseDown = useDown;
			return;
		}
		if (useDown && !this.wasUseDown && Inv.cursorEmpty(player) && player.getOffHandStack().isOf(Items.SHIELD)
			&& weaponMatches(player.getMainHandStack())) {
			Inv.swapScreenSlots(player, Inv.screenSlotForMain(Inv.selectedSlot(player)), Inv.OFFHAND_SCREEN_SLOT);
			this.swapped = true;
			Inv.useItem(player, Hand.MAIN_HAND);
			this.blockTicksLeft = this.delayTicks.intValue();
		}
		this.wasUseDown = useDown;
	}

	private boolean weaponMatches(net.minecraft.item.ItemStack stack) {
		boolean sword = stack.getItem() instanceof SwordItem;
		boolean axe = stack.getItem() instanceof net.minecraft.item.AxeItem;
		return switch (this.weaponType.getValue()) {
			case "Axe" -> axe;
			case "Both" -> sword || axe;
			default -> sword;
		};
	}

	private void swapBack() {
		var player = Mc.player();
		if (player != null && Inv.cursorEmpty(player)) {
			Inv.swapScreenSlots(player, Inv.screenSlotForMain(Inv.selectedSlot(player)), Inv.OFFHAND_SCREEN_SLOT);
		}
		this.swapped = false;
	}
}
