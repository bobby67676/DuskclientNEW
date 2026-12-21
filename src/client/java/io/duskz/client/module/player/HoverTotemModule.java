package io.duskz.client.module.player;

import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.item.Items;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Moves a totem into your offhand with a human-like randomized delay when
 * your health drops. Ported from Mochi HoverTotemModule (range settings are
 * exposed as separate min/max numbers).
 */
public class HoverTotemModule extends Module {
	private final NumberSetting healthThreshold = new NumberSetting("Health Threshold %", 10.0, 100.0, 50.0, 1.0);
	private final NumberSetting minDelayMs = new NumberSetting("Min Delay (ms)", 0.0, 2000.0, 120.0, 10.0);
	private final NumberSetting maxDelayMs = new NumberSetting("Max Delay (ms)", 0.0, 5000.0, 450.0, 10.0);
	private final BooleanSetting ignoreOffhand = new BooleanSetting("Ignore Offhand", false);

	private long deadline = -1;

	public HoverTotemModule() {
		super("Hover Totem", "Moves a totem to your offhand with a delay when hurt.", ModuleCategory.PLAYER);
		addSettings(this.healthThreshold, this.minDelayMs, this.maxDelayMs, this.ignoreOffhand);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		float maxHp = player.getMaxHealth();
		if (maxHp <= 0) {
			return;
		}
		float pct = player.getHealth() / maxHp * 100.0f;
		boolean needsTotem = pct <= this.healthThreshold.getValue()
			&& (this.ignoreOffhand.getValue() || !player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING));
		if (needsTotem && this.deadline < 0) {
			double min = this.minDelayMs.getValue();
			double max = Math.max(min, this.maxDelayMs.getValue());
			this.deadline = System.currentTimeMillis() + (long) ThreadLocalRandom.current().nextDouble(min, max + 1.0);
		}
		if (!needsTotem) {
			this.deadline = -1;
			return;
		}
		if (this.deadline >= 0 && System.currentTimeMillis() >= this.deadline) {
			this.deadline = -1;
			if (!Inv.cursorEmpty(player)) {
				return;
			}
			int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
			if (totem >= 0) {
				Inv.swapScreenSlots(player, Inv.OFFHAND_SCREEN_SLOT, Inv.screenSlotForMain(totem));
			}
		}
	}
}
