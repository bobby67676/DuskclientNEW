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

/** Rapidly throws XP bottles. Ported from Mochi FastXPModule / reference GUI "Fast EXP". */
public class FastXpModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Hold Use", "Hold Use", "Always");
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 10.0, 0.0, 1.0);
	private final BooleanSetting lookDown = new BooleanSetting("Look Down", true);

	private float savedPitch;
	private boolean pitchedDown;

	public FastXpModule() {
		super("Fast EXP", "Rapidly throws experience bottles.", ModuleCategory.PLAYER);
		addSettings(this.mode, this.delayTicks, this.lookDown);
	}

	@Override
	public void onDisable() {
		restorePitch();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		boolean active = this.mode.is("Always") || Mc.mc().options.useKey.isPressed();
		boolean holdingXp = player.getMainHandStack().isOf(Items.EXPERIENCE_BOTTLE);
		Hand hand = Hand.MAIN_HAND;
		if (!holdingXp && player.getOffHandStack().isOf(Items.EXPERIENCE_BOTTLE)) {
			holdingXp = true;
			hand = Hand.OFF_HAND;
		}
		if (!active || !holdingXp) {
			restorePitch();
			return;
		}
		if (this.delayTicks.getValue() > 0 && tickCount() % (this.delayTicks.intValue() + 1) != 0) {
			return;
		}
		if (this.lookDown.getValue() && !this.pitchedDown) {
			this.savedPitch = player.getPitch();
			player.setPitch(84.0f);
			this.pitchedDown = true;
		}
		Inv.useItem(player, hand);
	}

	private void restorePitch() {
		if (this.pitchedDown && Mc.player() != null) {
			Mc.player().setPitch(this.savedPitch);
		}
		this.pitchedDown = false;
	}
}
