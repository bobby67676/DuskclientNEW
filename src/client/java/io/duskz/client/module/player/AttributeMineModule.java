package io.duskz.client.module.player;

import net.minecraft.enchantment.Enchantments;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.hit.BlockHitResult;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Continuously holds the highest mining-attribute tool (destroy speed weighted
 * by Efficiency) while mining. From the reference GUI's Player column.
 */
public class AttributeMineModule extends Module {
	private final NumberSetting efficiencyWeight = new NumberSetting("Efficiency Weight", 0.0, 100.0, 35.0, 1.0);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int savedSlot = -1;
	private boolean active;

	public AttributeMineModule() {
		super("Attribute Mine", "Holds the best mining-attribute tool while mining.", ModuleCategory.PLAYER);
		addSettings(this.efficiencyWeight, this.swapBack);
	}

	@Override
	public void onDisable() {
		restore();
	}

	private float score(ItemStack stack, net.minecraft.block.BlockState state, RegistryEntry<net.minecraft.enchantment.Enchantment> efficiency) {
		float speed = Inv.destroySpeed(stack, state);
		int eff = 0;
		try {
			eff = stack.getEnchantments().getLevel(efficiency);
		} catch (RuntimeException ignored) {
		}
		return speed * (1.0f + eff * this.efficiencyWeight.floatValue() / 100.0f);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null || Mc.world() == null) {
			return;
		}
		boolean mining = Mc.mc().options.attackKey.isPressed() && Mc.crosshairBlock() != null;
		if (!mining) {
			restore();
			return;
		}
		BlockHitResult hit = Mc.crosshairBlock();
		var state = Mc.world().getBlockState(hit.getBlockPos());
		RegistryEntry<net.minecraft.enchantment.Enchantment> efficiency;
		try {
			efficiency = Mc.world().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.EFFICIENCY);
		} catch (RuntimeException e) {
			return;
		}
		int bestSlot = -1;
		float bestScore = -1.0f;
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty()) {
				continue;
			}
			float sc = score(s, state, efficiency);
			if (sc > bestScore) {
				bestScore = sc;
				bestSlot = i;
			}
		}
		if (bestSlot < 0) {
			restore();
			return;
		}
		float heldScore = score(player.getMainHandStack(), state, efficiency);
		if (bestSlot != Inv.selectedSlot(player) && bestScore > heldScore) {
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
