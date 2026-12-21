package io.duskz.client.module.combat;

import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Web macro: places a cobweb at the target's feet. Press the bind for a manual
 * web, or enable Auto Place to web nearby enemies automatically.
 * Ported from Mochi AutoWebModule.
 */
public class AutoWebModule extends Module {
	private final NumberSetting aimRange = new NumberSetting("Aim Range", 2.0, 8.0, 4.5, 0.1);
	private final NumberSetting placeDelay = new NumberSetting("Place Delay (ticks)", 0.0, 20.0, 2.0, 1.0);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);
	private final BooleanSetting autoPlace = new BooleanSetting("Auto Place", false);
	private final NumberSetting autoDelay = new NumberSetting("Auto Place Delay (ticks)", 0.0, 40.0, 10.0, 1.0);

	private long lastPlaceTick = -100;
	private int pendingRestore = -1;
	private int restoreIn;

	public AutoWebModule() {
		super("Auto Web", "Web macro (on key) and stun web (auto).", ModuleCategory.COMBAT);
		setActivation(true);
		setBind(71); // GLFW_KEY_G placeholder, user-rebindable
		addSettings(this.aimRange, this.placeDelay, this.swapBack, this.autoPlace, this.autoDelay);
	}

	@Override
	public void onActivate() {
		placeWeb();
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.pendingRestore >= 0) {
			if (--this.restoreIn <= 0) {
				Inv.selectSlot(player, this.pendingRestore);
				this.pendingRestore = -1;
			}
		}
		if (!this.autoPlace.getValue()) {
			return;
		}
		if (tickCount() - this.lastPlaceTick < this.autoDelay.getValue()) {
			return;
		}
		placeWeb();
	}

	private void placeWeb() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		var world = Mc.world();
		if (tickCount() - this.lastPlaceTick < this.placeDelay.getValue()) {
			return;
		}
		Entity target = Mc.crosshairEntity();
		if (!(target instanceof LivingEntity)) {
			FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
			Entity best = null;
			double bestD = this.aimRange.getValue();
			for (Entity e : world.getPlayers()) {
				if (e == player) {
					continue;
				}
				if (friends != null && friends.shouldIgnoreFriends() && io.duskz.client.core.ModuleManager.getInstance().isFriend(e)) {
					continue;
				}
				double d = player.distanceTo(e);
				if (d < bestD) {
					bestD = d;
					best = e;
				}
			}
			target = best;
		}
		if (target == null) {
			return;
		}
		BlockPos feet = target.getBlockPos();
		// Place the web inside the block at the target's feet using the ground face below.
		BlockPos ground = feet.down();
		if (world.getBlockState(feet).getBlock() == net.minecraft.block.Blocks.COBWEB) {
			return;
		}
		int slot = Inv.findInHotbar(player, s -> s.isOf(Items.COBWEB));
		if (slot < 0) {
			return;
		}
		int prev = Inv.selectedSlot(player);
		Inv.selectSlot(player, slot);
		Vec3d hitPos = Vec3d.ofCenter(ground).add(0, 0.5, 0);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, ground, false));
		if (this.swapBack.getValue()) {
			this.pendingRestore = prev;
			this.restoreIn = 2;
		}
		this.lastPlaceTick = tickCount();
	}
}
