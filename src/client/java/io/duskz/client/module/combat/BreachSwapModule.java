package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Switches to a Breach-enchanted mace when attacking with a sword.
 * Ported from Mochi BreachSwapModule.
 */
public class BreachSwapModule extends Module {
	private final BooleanSetting onlyCrits = new BooleanSetting("Only Crits", true);
	private final BooleanSetting ignoreShields = new BooleanSetting("Ignore Shields", true);
	private final BooleanSetting swordOnly = new BooleanSetting("Sword Only", true);

	private int pendingRestore = -1;
	private int restoreIn;
	private boolean prevAttack;

	public BreachSwapModule() {
		super("Breach Swap", "Switches to a Breach enchanted mace when attacking.", ModuleCategory.COMBAT);
		addSettings(this.onlyCrits, this.ignoreShields, this.swordOnly);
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
		if (!rising || Mc.mc().currentScreen != null) {
			return;
		}
		Entity target = Mc.crosshairEntity();
		if (!(target instanceof LivingEntity living)) {
			return;
		}
		if (this.swordOnly.getValue() && !isSword(player.getMainHandStack())) {
			return;
		}
		if (this.onlyCrits.getValue()) {
			boolean falling = player.getVelocity().y < -0.05 && !player.isOnGround() && !player.isSprinting();
			if (!falling) {
				return;
			}
		}
		if (!this.ignoreShields.getValue() && living.isBlocking()) {
			return;
		}
		if (player.getAttackCooldownProgress(0.5f) < 0.85f) {
			return;
		}
		RegistryEntry<net.minecraft.enchantment.Enchantment> breach = Mc.world().getRegistryManager()
			.getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.BREACH);
		int maceSlot = -1;
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty() || !s.getItem().getTranslationKey().contains("mace")) {
				continue;
			}
			if (s.getEnchantments().getLevel(breach) > 0) {
				maceSlot = i;
				break;
			}
		}
		if (maceSlot < 0 || maceSlot == Inv.selectedSlot(player)) {
			return;
		}
		this.pendingRestore = Inv.selectedSlot(player);
		this.restoreIn = 2;
		Inv.selectSlot(player, maceSlot);
		Inv.attackEntity(player, target);
		AimAssistModule.touchLastTarget(target);
	}

	static boolean isSword(ItemStack stack) {
		return stack != null && !stack.isEmpty() && stack.getItem().getTranslationKey().contains("_sword");
	}
}
