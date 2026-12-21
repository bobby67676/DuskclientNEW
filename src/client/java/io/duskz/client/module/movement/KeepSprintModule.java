package io.duskz.client.module.movement;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/**
 * Keeps sprinting after attacking. The actual sprint-keep is implemented in
 * the ClientPlayerEntity.tick mixin (sprint resets on attack); this module
 * registers the toggle. Ported from Mochi KeepSprintModule.
 */
public class KeepSprintModule extends Module {
	public KeepSprintModule() {
		super("Keep Sprint", "Keeps sprint after attacking.", ModuleCategory.MOVEMENT);
	}

	private long lastAttackTick = -100;
	private boolean wasAttackDown;

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null || Mc.mc() == null) {
			return;
		}
		boolean attackDown = Mc.mc().options.attackKey.isPressed();
		if (attackDown && !this.wasAttackDown) {
			this.lastAttackTick = tickCount();
		}
		this.wasAttackDown = attackDown;
		// Re-assert sprint shortly after attacking so it is not lost.
		if (tickCount() - this.lastAttackTick <= 3
			&& Mc.mc().options.forwardKey.isPressed()
			&& !player.isSneaking() && !player.isBlocking()
			&& player.getHungerManager().getFoodLevel() > 6) {
			player.setSprinting(true);
		}
	}
}
