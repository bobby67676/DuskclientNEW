package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.math.BlockPos;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/** Places water below you while falling, then picks it back up. Ported from Mochi AutoMLGModule. */
public class AutoMlgModule extends Module {
	private final NumberSetting fallDistance = new NumberSetting("Fall Distance", 1.0, 20.0, 3.0, 0.5);
	private final BooleanSetting pickUp = new BooleanSetting("Pick Up", true);

	private int savedSlot = -1;
	private boolean placedWater;
	private boolean swapped;

	public AutoMlgModule() {
		super("Auto MLG", "Places water when falling and picks it back up.", ModuleCategory.PLAYER);
		addSettings(this.fallDistance, this.pickUp);
	}

	@Override
	public void onDisable() {
		restore();
		this.placedWater = false;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null) {
			return;
		}
		// Pick the water back up once safely on the ground.
		if (this.placedWater && player.isOnGround() && player.getVelocity().y >= -0.1) {
			if (player.getMainHandStack().isOf(Items.BUCKET) && this.pickUp.getValue()) {
				player.setPitch(89.0f);
				Inv.useItem(player, Hand.MAIN_HAND);
			}
			restore();
			this.placedWater = false;
			return;
		}
		if (player.isOnGround() || player.getVelocity().y > -0.3 || player.fallDistance < this.fallDistance.getValue()) {
			return;
		}
		// Find the ground below.
		BlockPos below = findGroundBelow(player.getBlockPos());
		if (below == null) {
			return;
		}
		double heightAbove = player.getY() - (below.getY() + 1);
		if (heightAbove > 2.5) {
			return;
		}
		// Distance to solid ground is close: place water now.
		if (player.getMainHandStack().isOf(Items.WATER_BUCKET)) {
			placeWater(player);
			return;
		}
		int slot = Inv.findInHotbar(player, s -> s.isOf(Items.WATER_BUCKET));
		if (slot < 0) {
			return;
		}
		if (!this.swapped) {
			this.savedSlot = Inv.selectedSlot(player);
			this.swapped = true;
		}
		Inv.selectSlot(player, slot);
		placeWater(player);
	}

	private void placeWater(ClientPlayerEntity player) {
		player.setPitch(89.0f);
		Inv.useItem(player, Hand.MAIN_HAND);
		this.placedWater = true;
	}

	private BlockPos findGroundBelow(BlockPos pos) {
		BlockPos current = pos.down();
		for (int i = 0; i < 24; i++) {
			if (!Mc.world().isChunkLoaded(current)) {
				return null;
			}
			var state = Mc.world().getBlockState(current);
			if (!state.isAir() && !state.isReplaceable()) {
				return current;
			}
			current = current.down();
		}
		return null;
	}

	private void restore() {
		if (this.swapped && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.swapped = false;
		this.savedSlot = -1;
	}
}
