package io.duskz.client.module.combat;

import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ThreadLocalRandom;
import net.minecraft.entity.Entity;
import net.minecraft.entity.projectile.thrown.ThrownEnderpearlEntity;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.item.SwordItem;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Switches to your sword (or totem) the moment your pearl is thrown.
 * Ported from Mochi PearlSwitchModule.
 */
public class PearlSwitchModule extends Module {
	private final BooleanSetting sword = new BooleanSetting("Sword", true);
	private final BooleanSetting totem = new BooleanSetting("Totem", false);
	private final NumberSetting minDelayMs = new NumberSetting("Min Delay (ms)", 0.0, 1000.0, 0.0, 5.0);
	private final NumberSetting maxDelayMs = new NumberSetting("Max Delay (ms)", 0.0, 2000.0, 80.0, 5.0);

	private final Set<Integer> seenPearls = new HashSet<>();
	private long switchAt = -1;

	public PearlSwitchModule() {
		super("Pearl Switch", "Switches to sword or totem when your pearl is thrown.", ModuleCategory.COMBAT);
		addSettings(this.sword, this.totem, this.minDelayMs, this.maxDelayMs);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		var world = Mc.world();
		if (player == null || world == null) {
			return;
		}
		if (this.switchAt >= 0 && System.currentTimeMillis() >= this.switchAt) {
			this.switchAt = -1;
			switchWeapon(player);
		}
		for (Entity e : world.getEntities()) {
			if (e instanceof ThrownEnderpearlEntity pearl && pearl.getOwner() == player) {
				if (this.seenPearls.add(pearl.getId()) && this.switchAt < 0) {
					double min = this.minDelayMs.getValue();
					double max = Math.max(min, this.maxDelayMs.getValue());
					this.switchAt = System.currentTimeMillis()
						+ (long) ThreadLocalRandom.current().nextDouble(min, max + 1.0);
				}
			}
		}
		if (this.seenPearls.size() > 512) {
			this.seenPearls.clear();
		}
	}

	private void switchWeapon(net.minecraft.client.network.ClientPlayerEntity player) {
		int slot = -1;
		if (this.sword.getValue()) {
			slot = Inv.findInHotbar(player, s -> s.getItem() instanceof SwordItem);
		}
		if (slot < 0 && this.totem.getValue()) {
			slot = Inv.findInHotbar(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
		}
		if (slot < 0) {
			slot = Inv.findInHotbar(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
		}
		if (slot >= 0) {
			Inv.selectSlot(player, slot);
		}
	}
}
