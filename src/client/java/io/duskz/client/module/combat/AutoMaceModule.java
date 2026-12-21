package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.enchantment.Enchantments;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Automatically swaps to a mace and dives at targets while falling.
 * Ported from Mochi AutoMaceModule (density/breach aware).
 */
public class AutoMaceModule extends Module {
	private final NumberSetting aimRange = new NumberSetting("Aim Range", 2.0, 12.0, 6.0, 0.5);
	private final BooleanSetting densityOnly = new BooleanSetting("Density Only", false);
	private final NumberSetting minFallDist = new NumberSetting("Min Fall Dist", 0.0, 20.0, 2.0, 0.5);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);
	private final BooleanSetting weaponOnly = new BooleanSetting("Weapon Only", true);

	private int pendingRestore = -1;
	private int restoreIn;

	public AutoMaceModule() {
		super("Auto Mace", "Automatically swaps maces for attacks.", ModuleCategory.COMBAT);
		addSettings(this.aimRange, this.densityOnly, this.minFallDist, this.swapBack, this.weaponOnly);
	}

	@Override
	public void onDisable() {
		this.pendingRestore = -1;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null) {
			return;
		}
		if (this.pendingRestore >= 0) {
			if (--this.restoreIn <= 0) {
				Inv.selectSlot(player, this.pendingRestore);
				this.pendingRestore = -1;
			}
			return;
		}
		if (player.isOnGround() || player.fallDistance < this.minFallDist.getValue()) {
			return;
		}
		if (player.getVelocity().y > -0.25) {
			return;
		}
		if (this.weaponOnly.getValue() && !Inv.isWeapon(player.getMainHandStack())) {
			return;
		}
		Entity target = findTargetBelow(player);
		if (target == null) {
			return;
		}
		int maceSlot = findMace(player);
		if (maceSlot < 0) {
			return;
		}
		Vec3d eye = player.getEyePos();
		Vec3d point = Mc.closestPointOnBox(target.getBoundingBox(), eye);
		player.setYaw(Mc.yawTo(eye, point));
		player.setPitch(Mc.pitchTo(eye, point));
		if (maceSlot != Inv.selectedSlot(player)) {
			this.pendingRestore = Inv.selectedSlot(player);
			this.restoreIn = 3;
			Inv.selectSlot(player, maceSlot);
		}
		if (player.distanceTo(target) <= 4.5f && player.getAttackCooldownProgress(0.5f) >= 0.9f) {
			Inv.attackEntity(player, target);
			AimAssistModule.touchLastTarget(target);
		}
	}

	private Entity findTargetBelow(ClientPlayerEntity player) {
		Entity best = null;
		double bestD = Double.MAX_VALUE;
		for (Entity e : Mc.world().getEntities()) {
			if (!(e instanceof LivingEntity) || e == player) {
				continue;
			}
			double d = player.distanceTo(e);
			if (d <= this.aimRange.getValue() && e.getSyncedPos().y < player.getSyncedPos().y && d < bestD) {
				bestD = d;
				best = e;
			}
		}
		return best;
	}

	private int findMace(ClientPlayerEntity player) {
		RegistryEntry<net.minecraft.enchantment.Enchantment> density = null;
		if (this.densityOnly.getValue()) {
			try {
				density = Mc.world().getRegistryManager().getOrThrow(RegistryKeys.ENCHANTMENT).getOrThrow(Enchantments.DENSITY);
			} catch (RuntimeException ignored) {
			}
		}
		for (int i = 0; i < 9; i++) {
			ItemStack s = player.getInventory().getMainStacks().get(i);
			if (s.isEmpty() || !s.getItem().getTranslationKey().contains("mace")) {
				continue;
			}
			if (density != null && s.getEnchantments().getLevel(density) <= 0) {
				continue;
			}
			return i;
		}
		return -1;
	}
}
