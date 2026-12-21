package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.PotionContentsComponent;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Automatically throws health potions (and keeps Strength up when enabled).
 * Ported from Mochi AutoPotModule ("Automatically throws health potions").
 */
public class AutoPotModule extends Module {
	private final NumberSetting healthPercent = new NumberSetting("Health %", 5.0, 100.0, 45.0, 1.0);
	private final BooleanSetting strengthBuff = new BooleanSetting("Strength Buff", false);
	private final NumberSetting responseTicks = new NumberSetting("Response (ticks)", 0.0, 20.0, 1.0, 1.0);
	private final BooleanSetting silent = new BooleanSetting("Silent", true);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private enum Stage {IDLE, SWAPPED_IN, THROWN, SWAPPED_BACK}

	private Stage stage = Stage.IDLE;
	private int wait;
	private int potMainIndex = -1;
	private int savedSlot = -1;
	private float savedPitch;
	private boolean swappedIntoHotbar;

	public AutoPotModule() {
		super("Auto Pot", "Automatically throws health potions.", ModuleCategory.PLAYER);
		addSettings(this.healthPercent, this.strengthBuff, this.responseTicks, this.silent, this.swapBack);
	}

	@Override
	public void onDisable() {
		this.stage = Stage.IDLE;
		SilentRot.clear();
	}

	static boolean potionHasEffect(ItemStack stack, net.minecraft.registry.entry.RegistryEntry<net.minecraft.entity.effect.StatusEffect> effect) {
		PotionContentsComponent contents = stack.get(DataComponentTypes.POTION_CONTENTS);
		if (contents == null) {
			return false;
		}
		for (StatusEffectInstance e : contents.getEffects()) {
			if (e.getEffectType().matches(effect)) {
				return true;
			}
		}
		return false;
	}

	static boolean isSplashWith(ItemStack stack, net.minecraft.registry.entry.RegistryEntry<net.minecraft.entity.effect.StatusEffect> effect) {
		return stack != null && stack.isOf(Items.SPLASH_POTION) && potionHasEffect(stack, effect);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			this.stage = Stage.IDLE;
			return;
		}
		switch (this.stage) {
			case IDLE -> {
				if (this.wait > 0) {
					this.wait--;
					return;
				}
				startThrow(player);
			}
			case SWAPPED_IN -> throwPot(player);
			case THROWN -> {
				restorePitch(player);
				if (this.swappedIntoHotbar && this.potMainIndex >= 0 && Inv.cursorEmpty(player)) {
					Inv.swapMainSlots(player, Inv.selectedSlot(player), this.potMainIndex);
				}
				if (this.swapBack.getValue() && this.savedSlot >= 0) {
					Inv.selectSlot(player, this.savedSlot);
				}
				this.stage = Stage.IDLE;
				this.potMainIndex = -1;
				this.savedSlot = -1;
				this.swappedIntoHotbar = false;
				this.wait = this.responseTicks.intValue();
				SilentRot.clear();
			}
			case SWAPPED_BACK -> this.stage = Stage.THROWN;
		}
	}

	private void startThrow(ClientPlayerEntity player) {
		// Decide what we need.
		boolean needHeal = false;
		float maxHp = player.getMaxHealth();
		if (maxHp > 0 && player.getHealth() / maxHp * 100.0f <= this.healthPercent.getValue()) {
			needHeal = true;
		}
		boolean needStrength = this.strengthBuff.getValue() && player.getStatusEffect(StatusEffects.STRENGTH) == null;

		int healIndex = needHeal ? Inv.findInMain(player, s -> isSplashWith(s, StatusEffects.INSTANT_HEALTH)) : -1;
		int strengthIndex = needStrength ? Inv.findInMain(player, s -> isSplashWith(s, StatusEffects.STRENGTH)) : -1;

		// Offhand shortcut.
		if (healIndex < 0 && strengthIndex < 0) {
			ItemStack off = player.getOffHandStack();
			if (isSplashWith(off, StatusEffects.INSTANT_HEALTH) || isSplashWith(off, StatusEffects.STRENGTH)) {
				aimDown(player);
				Inv.useItem(player, Hand.OFF_HAND);
				restorePitch(player);
				this.wait = this.responseTicks.intValue();
			}
			return;
		}

		this.potMainIndex = healIndex >= 0 ? healIndex : strengthIndex;
		this.savedSlot = Inv.selectedSlot(player);
		aimDown(player);
		if (this.potMainIndex < 9) {
			Inv.selectSlot(player, this.potMainIndex);
			this.swappedIntoHotbar = false;
			this.stage = Stage.SWAPPED_IN;
		} else {
			if (!Inv.cursorEmpty(player)) {
				restorePitch(player);
				return;
			}
			Inv.swapMainSlots(player, Inv.selectedSlot(player), this.potMainIndex);
			this.swappedIntoHotbar = true;
			this.stage = Stage.SWAPPED_IN;
		}
	}

	private void throwPot(ClientPlayerEntity player) {
		Inv.useItem(player, Hand.MAIN_HAND);
		this.stage = Stage.THROWN;
	}

	private void aimDown(ClientPlayerEntity player) {
		this.savedPitch = player.getPitch();
		if (this.silent.getValue()) {
			SilentRot.set(player.getYaw(), 82.0f, tickCount());
		} else {
			player.setPitch(82.0f);
		}
	}

	private void restorePitch(ClientPlayerEntity player) {
		if (!this.silent.getValue()) {
			player.setPitch(this.savedPitch);
		}
	}
}
