package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.util.Mc;

/** Always sprints while moving forward. Ported from Mochi SprintModule. */
public class SprintModule extends Module {
	public SprintModule() {
		super("Sprint", "Automatically sprints when moving forward.", ModuleCategory.MOVEMENT);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.mc() == null) {
			return;
		}
		boolean forward = Mc.mc().options.forwardKey.isPressed();
		if (forward && !player.isSneaking() && !player.isBlocking() && player.getHungerManager().getFoodLevel() > 6) {
			player.setSprinting(true);
		}
	}
}
