package io.duskz.client.module.combat;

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
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Crossbow + minecart combo: places a minecart at your crosshair and fires a
 * loaded crossbow into it. Experimental. Ported from Mochi XbowCartModule.
 */
public class XbowCartModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Place + Shoot", "Place + Shoot", "Place Only");
	private final BooleanSetting safeMode = new BooleanSetting("Safe Mode", true);
	private final BooleanSetting safeFallback = new BooleanSetting("Safe Fallback", true);
	private final BooleanSetting silentSwap = new BooleanSetting("Silent Swap", true);

	private int savedSlot = -1;
	private int shootIn = -1;

	public XbowCartModule() {
		super("Xbow Cart", "Places a minecart and shoots it with a crossbow.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.mode, this.safeMode, this.safeFallback, this.silentSwap);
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
			|| s.isOf(Items.TNT_MINECART));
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
		if (this.mode.is("Place + Shoot")) {
			this.shootIn = 3;
		} else {
			restore();
		}
	}

	@Override
	public void onTick() {
		if (this.shootIn < 0) {
			return;
		}
		if (--this.shootIn > 0) {
			return;
		}
		this.shootIn = -1;
		var player = Mc.player();
		if (player == null) {
			restore();
			return;
		}
		int xbow = Inv.findInHotbar(player, s -> s.isOf(Items.CROSSBOW));
		if (xbow >= 0) {
			Inv.selectSlot(player, xbow);
			Inv.useItem(player, Hand.MAIN_HAND);
		}
		restore();
	}

	private void restore() {
		if (this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
