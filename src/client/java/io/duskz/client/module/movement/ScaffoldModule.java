package io.duskz.client.module.movement;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.BlockItem;
import net.minecraft.item.ItemStack;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Places blocks beneath you while walking. Ported from Mochi ScaffoldModule. */
public class ScaffoldModule extends Module {
	private final NumberSetting delayTicks = new NumberSetting("Place Delay (ticks)", 0.0, 10.0, 1.0, 1.0);
	private final BooleanSetting rotate = new BooleanSetting("Rotate", true);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);

	private int savedSlot = -1;
	private boolean swapped;

	public ScaffoldModule() {
		super("Scaffold", "Places blocks under you as you walk.", ModuleCategory.MOVEMENT);
		addSettings(this.delayTicks, this.rotate, this.swapBack);
	}

	@Override
	public void onDisable() {
		restore();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null || Mc.mc().interactionManager == null) {
			return;
		}
		if (tickCount() % (this.delayTicks.intValue() + 1) != 0) {
			return;
		}
		BlockPos below = BlockPos.ofFloored(player.getX(), player.getY() - 0.5, player.getZ());
		if (!Mc.world().isChunkLoaded(below)) {
			return;
		}
		var stateBelow = Mc.world().getBlockState(below);
		if (!stateBelow.isAir() && !stateBelow.isReplaceable()) {
			restore();
			return;
		}
		// Find a support block to place against.
		BlockPos support = null;
		Direction face = null;
		for (Direction dir : Direction.values()) {
			if (dir == Direction.UP) {
				continue;
			}
			BlockPos neighbor = below.offset(dir);
			if (!Mc.world().isChunkLoaded(neighbor)) {
				continue;
			}
			if (!Mc.world().getBlockState(neighbor).isAir() && !Mc.world().getBlockState(neighbor).isReplaceable()) {
				support = neighbor;
				face = dir.getOpposite();
				break;
			}
		}
		if (support == null) {
			return;
		}
		// Ensure a block is in hand.
		ItemStack held = player.getMainHandStack();
		if (!(held.getItem() instanceof BlockItem)) {
			int slot = Inv.findInHotbar(player, s -> s.getItem() instanceof BlockItem);
			if (slot < 0) {
				restore();
				return;
			}
			if (!this.swapped) {
				this.savedSlot = Inv.selectedSlot(player);
				this.swapped = true;
			}
			Inv.selectSlot(player, slot);
			held = player.getMainHandStack();
		}
		if (this.rotate.getValue()) {
			Vec3d hitVec = Vec3d.ofCenter(support).add(
				face.getOffsetX() * 0.5, face.getOffsetY() * 0.5, face.getOffsetZ() * 0.5);
			player.setYaw(Mc.yawTo(player.getEyePos(), hitVec));
			player.setPitch(Mc.pitchTo(player.getEyePos(), hitVec));
		}
		BlockHitResult hit = new BlockHitResult(Vec3d.ofCenter(below), face, support, false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
	}

	private void restore() {
		if (this.swapped && this.swapBack.getValue() && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.swapped = false;
		this.savedSlot = -1;
	}
}
