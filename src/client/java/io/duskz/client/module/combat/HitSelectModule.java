package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Sprint/jump reset on hit for better knockback control.
 * Ported from Mochi HitSelectModule.
 */
public class HitSelectModule extends Module {
	private final BooleanSetting sprintReset = new BooleanSetting("Sprint Reset", true);
	private final BooleanSetting jumpReset = new BooleanSetting("Jump Reset", false);
	private final NumberSetting resetTicks = new NumberSetting("Reset Ticks", 1.0, 5.0, 1.0, 1.0);

	private int timer;
	private boolean prevAttack;

	public HitSelectModule() {
		super("Hit Select", "Resets sprint (and optionally jumps) when you land a hit.", ModuleCategory.COMBAT);
		addSettings(this.sprintReset, this.jumpReset, this.resetTicks);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.timer > 0) {
			this.timer--;
			if (this.timer == 0 && this.sprintReset.getValue()) {
				Mc.mc().options.sprintKey.setPressed(Mc.mc().options.sprintKey.isPressed());
			}
			return;
		}
		boolean attack = Mc.mc().options.attackKey.isPressed();
		boolean rising = attack && !this.prevAttack;
		this.prevAttack = attack;
		if (!rising) {
			return;
		}
		if (Mc.crosshairEntity() == null) {
			return;
		}
		if (player.getAttackCooldownProgress(0.5f) < 0.85f) {
			return;
		}
		if (this.sprintReset.getValue()) {
			player.setSprinting(false);
			Mc.mc().options.sprintKey.setPressed(false);
			this.timer = this.resetTicks.intValue();
		}
		if (this.jumpReset.getValue() && player.isOnGround()) {
			Mc.mc().options.jumpKey.setPressed(true);
			// released next tick by timer path below via a one-tick press
			this.timer = Math.max(1, this.timer);
		}
		AimAssistModule.touchLastTarget(Mc.crosshairEntity());
	}
}
