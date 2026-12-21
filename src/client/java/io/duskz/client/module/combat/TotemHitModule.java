package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Switches to a sword when attacking with a totem in hand, then swaps back.
 * Ported from Mochi TotemHitModule.
 */
public class TotemHitModule extends Module {
	private final NumberSetting switchDelay = new NumberSetting("Switch Delay (ticks)", 1.0, 10.0, 2.0, 1.0);

	private int pendingRestore = -1;
	private int restoreIn;
	private boolean prevAttack;

	public TotemHitModule() {
		super("Totem Hit", "Switches to sword when attacking with totem.", ModuleCategory.COMBAT);
		addSettings(this.switchDelay);
	}

	@Override
	public void onDisable() {
		this.pendingRestore = -1;
		this.prevAttack = false;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.pendingRestore >= 0) {
			if (--this.restoreIn <= 0) {
				Inv.selectSlot(player, this.pendingRestore);
				this.pendingRestore = -1;
			}
			return;
		}
		boolean attack = Mc.mc().options.attackKey.isPressed();
		boolean rising = attack && !this.prevAttack;
		this.prevAttack = attack;
		if (!rising) {
			return;
		}
		if (!player.getMainHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
			return;
		}
		Entity target = Mc.crosshairEntity();
		if (target == null) {
			return;
		}
		int swordSlot = Inv.findInHotbar(player, TotemHitModule::isOtherWeapon);
		if (swordSlot < 0) {
			return;
		}
		this.pendingRestore = Inv.selectedSlot(player);
		this.restoreIn = this.switchDelay.intValue();
		Inv.selectSlot(player, swordSlot);
		Inv.attackEntity(player, target);
		AimAssistModule.touchLastTarget(target);
	}

	private static boolean isOtherWeapon(net.minecraft.item.ItemStack s) {
		return Inv.isWeapon(s) && !s.isOf(Items.TOTEM_OF_UNDYING);
	}
}
