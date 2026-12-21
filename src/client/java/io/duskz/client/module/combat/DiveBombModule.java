package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Swaps to a mace and dives when you fall fast. From the reference GUI's Misc column. */
public class DiveBombModule extends Module {
	private final NumberSetting fallSpeed = new NumberSetting("Fall Speed", 0.5, 4.0, 1.2, 0.1);
	private final BooleanSetting lookDown = new BooleanSetting("Look Down", true);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int savedSlot = -1;
	private boolean diving;
	private float savedPitch;

	public DiveBombModule() {
		super("Dive Bomb", "Dives with a mace when falling fast.", ModuleCategory.COMBAT);
		addSettings(this.fallSpeed, this.lookDown, this.swapBack);
	}

	@Override
	public void onDisable() {
		restore();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		boolean fallingFast = !player.isOnGround() && player.getVelocity().y < -this.fallSpeed.getValue()
			&& !player.isFallFlying();
		if (fallingFast && !this.diving) {
			int mace = Inv.findInHotbar(player, s -> s.isOf(Items.MACE));
			if (mace < 0) {
				return;
			}
			this.savedSlot = Inv.selectedSlot(player);
			Inv.selectSlot(player, mace);
			this.savedPitch = player.getPitch();
			this.diving = true;
		}
		if (this.diving) {
			if (this.lookDown.getValue()) {
				player.setPitch(89.0f);
			}
			if (player.isOnGround()) {
				restore();
			}
		}
	}

	private void restore() {
		if (!this.diving) {
			return;
		}
		this.diving = false;
		if (Mc.player() == null) {
			return;
		}
		if (this.lookDown.getValue()) {
			Mc.player().setPitch(this.savedPitch);
		}
		if (this.swapBack.getValue() && this.savedSlot >= 0) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
