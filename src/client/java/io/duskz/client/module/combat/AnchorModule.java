package io.duskz.client.module.combat;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.client.network.ClientPlayerEntity;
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
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Charges and detonates nearby respawn anchors (Nether). Ported from Mochi AnchorModule.
 */
public class AnchorModule extends Module {
	private final BooleanSetting useTotem = new BooleanSetting("Use Totem", true);
	private final BooleanSetting onlyOwnAnchors = new BooleanSetting("Only Own Anchors", false);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);
	private final NumberSetting fillDelayMs = new NumberSetting("Fill Delay (ms)", 0.0, 3000.0, 250.0, 25.0);
	private final NumberSetting explodeDelayMs = new NumberSetting("Explode Delay (ms)", 0.0, 3000.0, 400.0, 25.0);

	private final Set<BlockPos> ownAnchors = new HashSet<>();
	private BlockPos current;
	private long stageAt;
	private boolean filled;
	private int savedSlot = -1;

	public AnchorModule() {
		super("Anchor", "Charges and explodes nearby respawn anchors.", ModuleCategory.COMBAT);
		addSettings(this.useTotem, this.onlyOwnAnchors, this.swapBack, this.fillDelayMs, this.explodeDelayMs);
	}

	@Override
	public void onDisable() {
		this.current = null;
		this.filled = false;
		restoreSlot();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null || Mc.mc().interactionManager == null) {
			return;
		}
		String dim = Mc.world().getRegistryKey().getValue().getPath();
		if (!dim.contains("nether")) {
			return;
		}
		long now = System.currentTimeMillis();
		if (this.current == null) {
			this.current = findAnchor(player);
			this.filled = false;
			this.stageAt = now;
			return;
		}
		var state = Mc.world().getBlockState(this.current);
		if (!state.isOf(Blocks.RESPAWN_ANCHOR)) {
			this.current = null;
			restoreSlot();
			return;
		}
		int charges = state.get(RespawnAnchorBlock.CHARGES);
		if (!this.filled) {
			if (charges > 0) {
				this.filled = true;
				this.stageAt = now;
				return;
			}
			if (now - this.stageAt < this.fillDelayMs.getValue()) {
				return;
			}
			fillAnchor(player);
			return;
		}
		if (now - this.stageAt < this.explodeDelayMs.getValue()) {
			return;
		}
		explodeAnchor(player);
	}

	private BlockPos findAnchor(ClientPlayerEntity player) {
		int r = 4;
		BlockPos center = player.getBlockPos();
		BlockPos best = null;
		double bestDist = Double.MAX_VALUE;
		for (int dx = -r; dx <= r; dx++) {
			for (int dy = -2; dy <= 2; dy++) {
				for (int dz = -r; dz <= r; dz++) {
					BlockPos pos = center.add(dx, dy, dz);
					if (!Mc.world().isChunkLoaded(pos)) {
						continue;
					}
					if (Mc.world().getBlockState(pos).isOf(Blocks.RESPAWN_ANCHOR)) {
						if (this.onlyOwnAnchors.getValue() && !this.ownAnchors.contains(pos)) {
							continue;
						}
						double d = pos.getSquaredDistance(center);
						if (d < bestDist) {
							bestDist = d;
							best = pos.toImmutable();
						}
					}
				}
			}
		}
		return best;
	}

	private void fillAnchor(ClientPlayerEntity player) {
		int glow = Inv.findInMain(player, s -> s.isOf(Items.GLOWSTONE));
		if (glow < 0) {
			this.current = null;
			return;
		}
		aimAt(player, Vec3d.ofCenter(this.current));
		if (glow < 9) {
			selectSaving(player, glow);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), glow);
		} else {
			return;
		}
		var hit = new BlockHitResult(Vec3d.ofCenter(this.current), Direction.UP, this.current, false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		this.ownAnchors.add(this.current);
		this.filled = true;
		this.stageAt = System.currentTimeMillis();
	}

	private void explodeAnchor(ClientPlayerEntity player) {
		if (this.useTotem.getValue() && !player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
			int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
			if (totem >= 0 && Inv.cursorEmpty(player)) {
				Inv.swapScreenSlots(player, Inv.OFFHAND_SCREEN_SLOT, Inv.screenSlotForMain(totem));
			}
		}
		// Empty hand (or any item) interacting with a charged anchor explodes it.
		aimAt(player, Vec3d.ofCenter(this.current));
		var hit = new BlockHitResult(Vec3d.ofCenter(this.current), Direction.UP, this.current, false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		restoreSlot();
		this.current = null;
	}

	private void aimAt(ClientPlayerEntity player, Vec3d target) {
		player.setYaw(Mc.yawTo(player.getEyePos(), target));
		player.setPitch(Mc.pitchTo(player.getEyePos(), target));
	}

	private void selectSaving(ClientPlayerEntity player, int slot) {
		if (this.savedSlot < 0) {
			this.savedSlot = Inv.selectedSlot(player);
		}
		Inv.selectSlot(player, slot);
	}

	private void restoreSlot() {
		if (this.swapBack.getValue() && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
