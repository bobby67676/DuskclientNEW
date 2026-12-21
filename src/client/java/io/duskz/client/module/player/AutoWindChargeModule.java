package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Throws a wind charge at your feet to launch you. Ported from Mochi AutoWindChargeModule. */
public class AutoWindChargeModule extends Module {
	private final ModeSetting aim = new ModeSetting("Aim", "Down", "Down", "Forward Down");
	private final ModeSetting mode = new ModeSetting("Mode", "Single", "Single", "Hold");
	private final NumberSetting speed = new NumberSetting("Speed", 0.5, 3.0, 1.0, 0.1);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int restoreIn = -1;
	private int savedSlot = -1;
	private float savedPitch;
	private boolean wasDown;

	public AutoWindChargeModule() {
		super("Auto Wind Charge", "Throws a wind charge to launch yourself.", ModuleCategory.PLAYER);
		setActivation(true);
		addSettings(this.aim, this.mode, this.speed, this.swapBack);
	}

	@Override
	public void onDisable() {
		restore();
	}

	@Override
	public void onActivate() {
		if (Mc.inGame()) {
			this.wasDown = false;
		}
	}

	@Override
	public void onTick() {
		// Activation modules do not tick while disabled; this body is used when
		// the module is toggled on from the GUI in Hold mode.
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.restoreIn == 0) {
			restore();
			return;
		}
		if (this.restoreIn > 0) {
			this.restoreIn--;
		}
		boolean down = io.duskz.client.core.ModuleManager.isBindDown(getBind());
		boolean wantThrow = this.mode.is("Hold") ? down : (down && !this.wasDown);
		this.wasDown = down;
		if (!wantThrow || this.restoreIn > 0) {
			return;
		}
		int slot = Inv.findInMain(player, s -> s.isOf(Items.WIND_CHARGE));
		if (slot < 0) {
			return;
		}
		this.savedSlot = Inv.selectedSlot(player);
		this.savedPitch = player.getPitch();
		if (slot < 9) {
			Inv.selectSlot(player, slot);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), slot);
		} else {
			return;
		}
		player.setPitch(this.aim.is("Down") ? 88.0f : 45.0f);
		Inv.useItem(player, Hand.MAIN_HAND);
		this.restoreIn = 2;
	}

	private void restore() {
		this.restoreIn = -1;
		if (Mc.player() == null) {
			return;
		}
		Mc.player().setPitch(this.savedPitch);
		if (this.swapBack.getValue() && this.savedSlot >= 0) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
