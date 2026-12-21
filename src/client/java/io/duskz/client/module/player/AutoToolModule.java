package io.duskz.client.module.player;

import net.minecraft.item.ItemStack;
import net.minecraft.util.hit.BlockHitResult;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Snaps to the fastest tool while breaking blocks. Ported from Mochi AutoToolModule. */
public class AutoToolModule extends Module {
	private final BooleanSetting onlyEffective = new BooleanSetting("Only Effective Tools", false);
	private final NumberSetting durabilityFloor = new NumberSetting("Durability Floor", 0.0, 500.0, 0.0, 1.0);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int savedSlot = -1;
	private boolean active;

	public AutoToolModule() {
		super("Auto Tool", "Snaps to the fastest tool while breaking blocks.", ModuleCategory.PLAYER);
		addSettings(this.onlyEffective, this.durabilityFloor, this.swapBack);
	}

	@Override
	public void onDisable() {
		restore();
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		boolean mining = Mc.mc().options.attackKey.isPressed() && Mc.crosshairBlock() != null;
		if (!mining) {
			restore();
			return;
		}
		BlockHitResult hit = Mc.crosshairBlock();
		var state = Mc.world().getBlockState(hit.getBlockPos());
		int bestSlot = -1;
		float bestSpeed = -1.0f;
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty()) {
				continue;
			}
			if (s.isDamageable() && s.getMaxDamage() - s.getDamage() < this.durabilityFloor.getValue()) {
				continue;
			}
			float speed = Inv.destroySpeed(s, state);
			if (this.onlyEffective.getValue() && speed <= 1.0f) {
				continue;
			}
			if (speed > bestSpeed) {
				bestSpeed = speed;
				bestSlot = i;
			}
		}
		if (bestSlot < 0) {
			restore();
			return;
		}
		// Only swap if the best tool is actually faster than what is in hand.
		float heldSpeed = Inv.destroySpeed(player.getMainHandStack(), state);
		if (bestSlot != Inv.selectedSlot(player) && bestSpeed > heldSpeed) {
			if (!this.active) {
				this.savedSlot = Inv.selectedSlot(player);
				this.active = true;
			}
			Inv.selectSlot(player, bestSlot);
		}
	}

	private void restore() {
		if (this.active && this.swapBack.getValue() && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.active = false;
		this.savedSlot = -1;
	}
}
