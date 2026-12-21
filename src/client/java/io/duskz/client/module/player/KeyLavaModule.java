package io.duskz.client.module.player;

import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Places a lava bucket at the block you are looking at. Ported from Mochi KeyLavaModule. */
public class KeyLavaModule extends Module {
	private final NumberSetting restoreDelayMs = new NumberSetting("Restore Delay (ms)", 0.0, 2000.0, 250.0, 25.0);

	private int savedSlot = -1;
	private long restoreAt = -1;

	public KeyLavaModule() {
		super("Key Lava", "Places lava where you look.", ModuleCategory.PLAYER);
		setActivation(true);
		addSettings(this.restoreDelayMs);
	}

	@Override
	public void onActivate() {
		if (!Mc.inGame() || Mc.crosshairBlock() == null || Mc.mc().interactionManager == null) {
			return;
		}
		var player = Mc.player();
		int slot = Inv.findInMain(player, s -> s.isOf(Items.LAVA_BUCKET));
		if (slot < 0) {
			return;
		}
		this.savedSlot = Inv.selectedSlot(player);
		if (slot < 9) {
			Inv.selectSlot(player, slot);
			Inv.useItem(player, Hand.MAIN_HAND);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), slot);
			Inv.useItem(player, Hand.MAIN_HAND);
		} else {
			return;
		}
		this.restoreAt = System.currentTimeMillis() + (long) this.restoreDelayMs.getValue();
	}

	@Override
	public void onTick() {
		if (this.restoreAt >= 0 && System.currentTimeMillis() >= this.restoreAt) {
			this.restoreAt = -1;
			if (this.savedSlot >= 0 && Mc.player() != null) {
				Inv.selectSlot(Mc.player(), this.savedSlot);
			}
			this.savedSlot = -1;
		}
	}
}
