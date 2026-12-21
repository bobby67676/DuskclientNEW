package io.duskz.client.module.combat;

import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Swaps to a spear to lunge, then swaps back. Ported from Mochi LungeSwapModule.
 */
public class LungeSwapModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Attack", "Attack", "Hold");
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);
	private final BooleanSetting swapBackToSlot = new BooleanSetting("Swap Back To Slot", false);
	private final NumberSetting swapBackSlot = new NumberSetting("Swap Back Slot", 1.0, 9.0, 1.0, 1.0);
	private final BooleanSetting holdToLunge = new BooleanSetting("Hold To Lunge", false);

	private int savedSlot = -1;
	private int restoreIn = -1;
	private boolean heldSpear;

	public LungeSwapModule() {
		super("Lunge Swap", "Swaps to a spear and lunges.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.mode, this.swapBack, this.swapBackToSlot, this.swapBackSlot, this.holdToLunge);
	}

	@Override
	public void onDisable() {
		restore();
	}

	@Override
	public void onActivate() {
		if (this.mode.is("Attack")) {
			lungeOnce();
		}
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.restoreIn == 0) {
			restore();
			return;
		}
		if (this.restoreIn > 0) {
			this.restoreIn--;
		}
		if (this.mode.is("Hold") || this.holdToLunge.getValue()) {
			boolean want = io.duskz.client.core.ModuleManager.isBindDown(getBind());
			if (want && !this.heldSpear) {
				equipSpear(player);
				this.heldSpear = true;
				Inv.useItem(player, Hand.MAIN_HAND);
			} else if (!want && this.heldSpear) {
				this.heldSpear = false;
				restore();
			}
		}
	}

	private void lungeOnce() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (equipSpear(player)) {
			Inv.useItem(player, Hand.MAIN_HAND);
			this.restoreIn = 2;
		}
	}

	private boolean equipSpear(net.minecraft.client.network.ClientPlayerEntity player) {
		if (isSpear(player.getMainHandStack())) {
			return true;
		}
		int slot = Inv.findInHotbar(player, s -> isSpear(s));
		if (slot < 0) {
			return false;
		}
		this.savedSlot = Inv.selectedSlot(player);
		Inv.selectSlot(player, slot);
		return true;
	}

	private boolean isSpear(net.minecraft.item.ItemStack stack) {
		return stack.isOf(Items.WOODEN_SPEAR) || stack.isOf(Items.STONE_SPEAR)
			|| stack.isOf(Items.COPPER_SPEAR) || stack.isOf(Items.IRON_SPEAR)
			|| stack.isOf(Items.GOLDEN_SPEAR) || stack.isOf(Items.DIAMOND_SPEAR)
			|| stack.isOf(Items.NETHERITE_SPEAR);
	}

	private void restore() {
		this.restoreIn = -1;
		this.heldSpear = false;
		if (Mc.player() == null || !this.swapBack.getValue()) {
			return;
		}
		int target = this.swapBackToSlot.getValue() ? this.swapBackSlot.intValue() - 1 : this.savedSlot;
		if (target >= 0) {
			Inv.selectSlot(Mc.player(), target);
		}
		this.savedSlot = -1;
	}
}
