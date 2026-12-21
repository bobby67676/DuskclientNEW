package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/** Automatically jumps when you take damage (jump reset). From the reference GUI's Movement column. */
public class JumpResetModule extends Module {
	private final BooleanSetting onlyOnGround = new BooleanSetting("Only On Ground", true);

	private int lastHurtTime;
	private boolean armed;

	public JumpResetModule() {
		super("Jump Reset", "Automatically jumps when hurt.", ModuleCategory.MOVEMENT);
		addSettings(this.onlyOnGround);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		int hurt = player.hurtTime;
		if (hurt > 0 && this.lastHurtTime == 0) {
			this.armed = true;
		}
		if (this.armed && hurt > 0) {
			if (!this.onlyOnGround.getValue() || player.isOnGround()) {
				player.jump();
				player.velocityDirty = true;
				this.armed = false;
			}
		}
		if (hurt == 0) {
			this.armed = false;
		}
		this.lastHurtTime = hurt;
	}
}
