package io.duskz.client.module.misc;

import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.screen.slot.SlotActionType;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Shift-clicks everything out of opened chests. From the reference GUI's Misc column. */
public class ChestStealerModule extends Module {
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 20.0, 2.0, 1.0);
	private final BooleanSetting ignoreTrashed = new BooleanSetting("Ignore Junk", true);

	public ChestStealerModule() {
		super("Chest Stealer", "Automatically loots opened chests.", ModuleCategory.MISC);
		addSettings(this.delayTicks, this.ignoreTrashed);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame() || Mc.mc().currentScreen == null) {
			return;
		}
		if (!(Mc.mc().currentScreen instanceof GenericContainerScreen)) {
			return;
		}
		var player = Mc.player();
		var handler = player.currentScreenHandler;
		if (handler == null) {
			return;
		}
		int delay = Math.max(0, this.delayTicks.intValue());
		if (delay > 0 && tickCount() % (delay + 1) != 0) {
			return;
		}
		// Container slots come first; player slots (27 main + 9 hotbar + 1 offhand) follow.
		int containerSlots = handler.slots.size() - 37;
		for (int i = 0; i < containerSlots; i++) {
			var slot = handler.slots.get(i);
			if (slot.hasStack() && !isJunk(slot.getStack())) {
				handler.onSlotClick(i, 0, SlotActionType.QUICK_MOVE, player);
			}
		}
	}

	private boolean isJunk(net.minecraft.item.ItemStack stack) {
		if (!this.ignoreTrashed.getValue()) {
			return false;
		}
		var item = stack.getItem();
		return item == net.minecraft.item.Items.DIRT
			|| item == net.minecraft.item.Items.COBBLESTONE
			|| item == net.minecraft.item.Items.GRAVEL
			|| item == net.minecraft.item.Items.ROTTEN_FLESH;
	}
}
