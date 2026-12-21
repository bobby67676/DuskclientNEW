package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Swaps to a hotbar spear and jabs enemies out to extended reach.
 * Ported from Mochi SpearReachModule. Note: servers may enforce their own
 * reach limits; the module simply attempts the attack like the original.
 */
public class SpearReachModule extends Module {
	private final BooleanSetting playersOnly = new BooleanSetting("Players Only", true);
	private final NumberSetting maxReach = new NumberSetting("Max Reach", 3.1, 5.0, 4.5, 0.1);

	private int pendingRestore = -1;
	private int restoreIn;
	private boolean prevAttack;

	public SpearReachModule() {
		super("Spear Reach", "Swaps to a hotbar spear and jabs enemies out to 4.5 blocks.", ModuleCategory.COMBAT);
		addSettings(this.playersOnly, this.maxReach);
	}

	@Override
	public void onDisable() {
		this.pendingRestore = -1;
		this.prevAttack = false;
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
		boolean attack = Mc.mc().options.attackKey.isPressed();
		boolean rising = attack && !this.prevAttack;
		this.prevAttack = attack;
		if (!rising) {
			return;
		}
		int spearSlot = Inv.findInHotbar(player, s -> s.getItem().getTranslationKey().contains("spear"));
		if (spearSlot < 0) {
			return;
		}
		Entity target = findTarget(player);
		if (target == null) {
			return;
		}
		if (spearSlot != Inv.selectedSlot(player)) {
			this.pendingRestore = Inv.selectedSlot(player);
			this.restoreIn = 2;
			Inv.selectSlot(player, spearSlot);
		}
		Inv.attackEntity(player, target);
		AimAssistModule.touchLastTarget(target);
	}

	private Entity findTarget(ClientPlayerEntity player) {
		Vec3d look = player.getRotationVec(1.0f);
		Entity best = null;
		double bestDot = 0.92;
		for (Entity e : Mc.world().getEntities()) {
			if (!(e instanceof LivingEntity) || e == player) {
				continue;
			}
			if (this.playersOnly.getValue() && !(e instanceof net.minecraft.entity.player.PlayerEntity)) {
				continue;
			}
			double d = player.distanceTo(e);
			if (d > this.maxReach.floatValue()) {
				continue;
			}
			Vec3d to = e.getSyncedPos().add(0, e.getBoundingBox().getLengthY() / 2.0, 0).subtract(player.getEyePos());
			double len = to.length();
			if (len < 1.0E-4) {
				continue;
			}
			double dot = look.dotProduct(to.multiply(1.0 / len));
			if (dot > bestDot) {
				bestDot = dot;
				best = e;
			}
		}
		return best;
	}
}
