package io.duskz.client.module.combat;

import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Places a respawn anchor (and glowstone) at your crosshair on activation. Ported from Mochi KeyAnchorModule. */
public class KeyAnchorModule extends Module {
	private final NumberSetting delayMs = new NumberSetting("Delay (MS)", 0.0, 2000.0, 0.0, 10.0);
	private final NumberSetting restoreDelayMs = new NumberSetting("Restore Delay (ms)", 0.0, 2000.0, 250.0, 25.0);

	private int savedSlot = -1;
	private long restoreAt = -1;
	private long activateAt = -1;

	public KeyAnchorModule() {
		super("Key Anchor", "Places a respawn anchor where you look.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.delayMs, this.restoreDelayMs);
	}

	@Override
	public void onActivate() {
		if (!Mc.inGame() || Mc.crosshairBlock() == null) {
			return;
		}
		this.activateAt = System.currentTimeMillis() + (long) this.delayMs.getValue();
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.restoreAt >= 0 && System.currentTimeMillis() >= this.restoreAt) {
			this.restoreAt = -1;
			if (this.savedSlot >= 0) {
				Inv.selectSlot(player, this.savedSlot);
			}
			this.savedSlot = -1;
			return;
		}
		if (this.activateAt < 0 || System.currentTimeMillis() < this.activateAt) {
			return;
		}
		this.activateAt = -1;
		int anchor = Inv.findInMain(player, s -> s.isOf(Items.RESPAWN_ANCHOR));
		if (anchor < 0) {
			return;
		}
		this.savedSlot = Inv.selectedSlot(player);
		if (anchor < 9) {
			Inv.selectSlot(player, anchor);
			Inv.useItem(player, Hand.MAIN_HAND);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), anchor);
			Inv.useItem(player, Hand.MAIN_HAND);
		} else {
			return;
		}
		this.restoreAt = System.currentTimeMillis() + (long) this.restoreDelayMs.getValue();
	}
}
