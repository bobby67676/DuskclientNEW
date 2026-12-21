package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Throws splash buff potions (Speed/Strength) when the effect is missing. From the reference GUI's Player column. */
public class AutoBuffModule extends Module {
	private final BooleanSetting speedBuff = new BooleanSetting("Speed", true);
	private final BooleanSetting strengthBuff = new BooleanSetting("Strength", true);
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 40.0, 4.0, 1.0);
	private final BooleanSetting lookDown = new BooleanSetting("Look Down", true);

	private long lastThrowTick = -100;
	private int pendingRestore = -1;
	private int restoreIn;
	private float savedPitch;

	public AutoBuffModule() {
		super("Auto Buff", "Throws splash potions to keep Speed/Strength up.", ModuleCategory.PLAYER);
		addSettings(this.speedBuff, this.strengthBuff, this.delayTicks, this.lookDown);
	}

	@Override
	public void onDisable() {
		this.pendingRestore = -1;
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
				player.setPitch(this.savedPitch);
				this.pendingRestore = -1;
			}
			return;
		}
		if (tickCount() - this.lastThrowTick < this.delayTicks.getValue()) {
			return;
		}
		net.minecraft.registry.entry.RegistryEntry<net.minecraft.entity.effect.StatusEffect> wanted = null;
		if (this.speedBuff.getValue() && player.getStatusEffect(StatusEffects.SPEED) == null) {
			wanted = StatusEffects.SPEED;
		} else if (this.strengthBuff.getValue() && player.getStatusEffect(StatusEffects.STRENGTH) == null) {
			wanted = StatusEffects.STRENGTH;
		}
		if (wanted == null) {
			return;
		}
		final var effect = wanted;
		int idx = Inv.findInMain(player, s -> s.isOf(Items.SPLASH_POTION) && AutoPotModule.potionHasEffect(s, effect));
		if (idx < 0) {
			// Offhand fallback.
			if (AutoPotModule.isSplashWith(player.getOffHandStack(), effect)) {
				throwWith(player, -1, Hand.OFF_HAND);
			}
			return;
		}
		if (idx < 9) {
			throwWith(player, idx, Hand.MAIN_HAND);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), idx);
			throwWith(player, idx, Hand.MAIN_HAND);
		}
	}

	private void throwWith(ClientPlayerEntity player, int hotbarSlot, Hand hand) {
		int prev = Inv.selectedSlot(player);
		if (hand == Hand.MAIN_HAND && hotbarSlot >= 0) {
			if (hotbarSlot < 9) {
				Inv.selectSlot(player, hotbarSlot);
			}
			this.pendingRestore = prev;
			this.restoreIn = 2;
		}
		this.savedPitch = player.getPitch();
		if (this.lookDown.getValue()) {
			player.setPitch(84.0f);
		}
		Inv.useItem(player, hand);
		this.lastThrowTick = tickCount();
		if (hand == Hand.OFF_HAND && this.lookDown.getValue()) {
			player.setPitch(this.savedPitch);
		}
	}
}
