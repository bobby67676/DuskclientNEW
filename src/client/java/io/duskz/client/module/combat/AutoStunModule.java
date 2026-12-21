package io.duskz.client.module.combat;

import java.util.Random;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Sword-to-axe shield stunner: swaps to an axe and hits blocking targets.
 * Ported from Mochi AutoStunModule.
 */
public class AutoStunModule extends Module {
	private final NumberSetting breakChance = new NumberSetting("Break Chance (%)", 0.0, 100.0, 100.0, 1.0);
	private final BooleanSetting onlyWeapon = new BooleanSetting("Only Weapon", true);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private final Random random = new Random();
	private int pendingRestore = -1;
	private int restoreIn;
	private boolean prevAttack;
	private long cooldownUntil;

	public AutoStunModule() {
		super("Auto Stun", "Sword-to-axe shield stunner.", ModuleCategory.COMBAT);
		addSettings(this.breakChance, this.onlyWeapon, this.swapBack);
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
		if (!rising || System.currentTimeMillis() < this.cooldownUntil) {
			return;
		}
		Entity target = Mc.crosshairEntity();
		if (!(target instanceof LivingEntity living) || !living.isBlocking()) {
			return;
		}
		if (this.onlyWeapon.getValue() && !BreachSwapModule.isSword(player.getMainHandStack())) {
			return;
		}
		if (this.random.nextDouble() * 100.0 > this.breakChance.getValue()) {
			return;
		}
		int axeSlot = Inv.findInHotbar(player, s -> s.getItem().getTranslationKey().contains("axe"));
		if (axeSlot < 0) {
			return;
		}
		this.pendingRestore = this.swapBack.getValue() ? Inv.selectedSlot(player) : -1;
		this.restoreIn = 2;
		Inv.selectSlot(player, axeSlot);
		Inv.attackEntity(player, target);
		AimAssistModule.touchLastTarget(target);
		this.cooldownUntil = System.currentTimeMillis() + 250;
	}
}
