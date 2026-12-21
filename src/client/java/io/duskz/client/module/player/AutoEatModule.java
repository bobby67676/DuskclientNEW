package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Automatically eats when hungry. Ported from Anubis AutoEatModule. */
public class AutoEatModule extends Module {
	private final NumberSetting hungerThreshold = new NumberSetting("Hunger Threshold", 1.0, 19.0, 14.0, 1.0);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int savedSlot = -1;
	private boolean eating;

	public AutoEatModule() {
		super("Auto Eat", "Automatically eats food when hungry.", ModuleCategory.PLAYER);
		addSettings(this.hungerThreshold, this.swapBack);
	}

	@Override
	public void onDisable() {
		stopEating();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		int hunger = player.getHungerManager().getFoodLevel();
		if (this.eating) {
			if (hunger >= 20 || !player.isUsingItem()) {
				// keep holding use until full or the item runs out
				if (hunger >= 20 || !Inv.isFood(player.getMainHandStack())) {
					stopEating();
				}
			}
			return;
		}
		if (hunger > this.hungerThreshold.getValue()) {
			return;
		}
		if (player.getHealth() >= player.getMaxHealth() && hunger > 10) {
			return;
		}
		if (Inv.isFood(player.getMainHandStack())) {
			startEating(player);
			return;
		}
		int slot = Inv.findInHotbar(player, Inv::isFood);
		if (slot >= 0) {
			this.savedSlot = Inv.selectedSlot(player);
			Inv.selectSlot(player, slot);
			startEating(player);
			return;
		}
		int main = Inv.findInMain(player, Inv::isFood);
		if (main >= 0 && Inv.cursorEmpty(player)) {
			this.savedSlot = Inv.selectedSlot(player);
			Inv.swapMainSlots(player, this.savedSlot, main);
			startEating(player);
		}
	}

	private void startEating(ClientPlayerEntity player) {
		this.eating = true;
		Mc.mc().options.useKey.setPressed(true);
	}

	private void stopEating() {
		this.eating = false;
		if (Mc.mc() != null) {
			Mc.mc().options.useKey.setPressed(false);
		}
		if (this.swapBack.getValue() && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
