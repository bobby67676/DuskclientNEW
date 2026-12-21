package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Automatically resets sprint by tapping the sprint key on each landed hit to
 * keep combos going. Ported from Mochi AutoComboModule.
 */
public class AutoComboModule extends Module {
	private final BooleanSetting onlyOnGround = new BooleanSetting("Only On Ground", false);
	private final NumberSetting resetTicks = new NumberSetting("Reset Ticks", 1.0, 4.0, 1.0, 1.0);

	private int cooldown;
	private boolean wasAttacking;

	public AutoComboModule() {
		super("Auto Combo", "Automatically resets your sprint by tapping the sprint key on hits.", ModuleCategory.COMBAT);
		addSettings(this.onlyOnGround, this.resetTicks);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.cooldown > 0) {
			this.cooldown--;
			if (this.cooldown == 0) {
				Mc.mc().options.sprintKey.setPressed(true);
			}
			return;
		}
		boolean attacking = Mc.mc().options.attackKey.isPressed() && Mc.crosshairEntity() != null;
		if (attacking && this.wasAttacking) {
			// repeated hit while holding attack
		}
		if (attacking && player.getAttackCooldownProgress(0.5f) >= 0.95f) {
			if (this.onlyOnGround.getValue() && !player.isOnGround()) {
				this.wasAttacking = attacking;
				return;
			}
			player.setSprinting(false);
			Mc.mc().options.sprintKey.setPressed(false);
			this.cooldown = this.resetTicks.intValue();
		}
		this.wasAttacking = attacking;
	}
}
