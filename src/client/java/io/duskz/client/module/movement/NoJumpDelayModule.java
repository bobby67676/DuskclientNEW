package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/** Removes the client-side jump cooldown. Ported from Mochi NoJumpDelayModule. */
public class NoJumpDelayModule extends Module {
	private final BooleanSetting jumpReset = new BooleanSetting("Jump Reset", false);

	public NoJumpDelayModule() {
		super("No Jump Delay", "Removes the client-side jump cooldown.", ModuleCategory.MOVEMENT);
		addSettings(this.jumpReset);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		((io.duskz.client.mixin.LivingEntityAccessor) (Object) player).duskz$setJumpingCooldown(0);
		if (this.jumpReset.getValue() && Mc.mc() != null) {
			// Holding jump while on ground keeps auto-jumping, like a jump reset.
			if (player.isOnGround() && Mc.mc().options.jumpKey.isPressed()) {
				player.jump();
			}
		}
	}
}
