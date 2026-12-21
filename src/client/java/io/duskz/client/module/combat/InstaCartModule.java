package io.duskz.client.module.combat;

import net.minecraft.block.Blocks;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Instant minecart tech: places a minecart and breaks it immediately for a
 * burst of damage. Experimental. Ported from Mochi InstaCartModule.
 */
public class InstaCartModule extends Module {
	private final ModeSetting aimMode = new ModeSetting("Aim Mode", "Down", "Down", "Forward");
	private final BooleanSetting safeMode = new BooleanSetting("Safe Mode", true);
	private final BooleanSetting safeFallback = new BooleanSetting("Safe Fallback", true);
	private final BooleanSetting autoRelease = new BooleanSetting("Auto Release", true);
	private final NumberSetting releaseChargeMs = new NumberSetting("Release Charge (ms)", 0.0, 1000.0, 30.0, 5.0);
	private final NumberSetting releaseMargin = new NumberSetting("Release Margin", 0.5, 4.0, 1.5, 0.1);

	private BlockPos cartPos;
	private long placedAt = -1;
	private int savedSlot = -1;

	public InstaCartModule() {
		super("Insta Cart", "Places and instantly breaks a minecart.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.aimMode, this.safeMode, this.safeFallback, this.autoRelease, this.releaseChargeMs, this.releaseMargin);
	}

	@Override
	public void onActivate() {
		var player = Mc.player();
		if (player == null || Mc.world() == null || Mc.mc().interactionManager == null) {
			return;
		}
		if (this.safeMode.getValue() && player.getHealth() < 8.0f) {
			return;
		}
		BlockPos placePos = Mc.crosshairBlock() != null
			? Mc.crosshairBlock().getBlockPos().up()
			: BlockPos.ofFloored(player.getX(), player.getY(), player.getZ());
		if (Mc.world().getBlockState(placePos.down()).isAir()) {
			return;
		}
		int cart = Inv.findInMain(player, s -> s.isOf(Items.MINECART) || s.isOf(Items.CHEST_MINECART)
			|| s.isOf(Items.TNT_MINECART) || s.isOf(Items.FURNACE_MINECART));
		if (cart < 0) {
			return;
		}
		this.savedSlot = Inv.selectedSlot(player);
		if (cart < 9) {
			Inv.selectSlot(player, cart);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), cart);
		} else {
			return;
		}
		var hit = new BlockHitResult(Vec3d.ofCenter(placePos), Direction.DOWN, placePos.down(), false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		this.cartPos = placePos.toImmutable();
		this.placedAt = System.currentTimeMillis();
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null || this.cartPos == null || this.placedAt < 0) {
			return;
		}
		if (!this.autoRelease.getValue()) {
			return;
		}
		if (System.currentTimeMillis() - this.placedAt < this.releaseChargeMs.getValue()) {
			return;
		}
		double dist = player.getSyncedPos().distanceTo(Vec3d.ofCenter(this.cartPos));
		boolean inMargin = dist > this.releaseMargin.getValue();
		if (!inMargin && !this.safeFallback.getValue()) {
			return;
		}
		Vec3d target = Vec3d.ofCenter(this.cartPos);
		player.setYaw(Mc.yawTo(player.getEyePos(), target));
		player.setPitch(Mc.pitchTo(player.getEyePos(), target));
		Mc.mc().options.attackKey.setPressed(true);
		Mc.mc().options.attackKey.setPressed(false);
		player.swingHand(Hand.MAIN_HAND);
		if (this.savedSlot >= 0) {
			Inv.selectSlot(player, this.savedSlot);
		}
		this.savedSlot = -1;
		this.cartPos = null;
		this.placedAt = -1;
	}
}
