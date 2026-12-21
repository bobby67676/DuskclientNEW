package io.duskz.client.module.combat;

import net.minecraft.block.Blocks;
import net.minecraft.block.RespawnAnchorBlock;
import net.minecraft.entity.Entity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import net.minecraft.world.World;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Automatically places, charges and detonates respawn anchors near enemies in
 * the Nether. Ported from Mochi AnchorModule/AutoAnchorModule (simplified
 * single-anchor state machine).
 */
public class AutoAnchorModule extends Module {
	private final NumberSetting range = new NumberSetting("Range", 4.0, 16.0, 10.0, 0.5);
	private final NumberSetting chargeDelay = new NumberSetting("Charge Delay (ticks)", 0.0, 20.0, 2.0, 1.0);
	private final NumberSetting explodeRange = new NumberSetting("Explode Range", 2.0, 8.0, 4.5, 0.1);
	private final BooleanSetting swapBack = new BooleanSetting("Swap Back", true);
	private final BooleanSetting aim = new BooleanSetting("Aim", true);

	private int state; // 0 idle, 1 place, 2 charge, 3 wait for enemy, 4 explode cooldown
	private BlockPos anchorPos;
	private long lastActionTick;
	private int savedSlot = -1;
	private int glowSlot = -1;
	private int anchorSlot = -1;

	public AutoAnchorModule() {
		super("Auto Anchor", "Places, charges and detonates anchors near enemies in the Nether.", ModuleCategory.COMBAT);
		addSettings(this.range, this.chargeDelay, this.explodeRange, this.swapBack, this.aim);
	}

	@Override
	public void onDisable() {
		this.state = 0;
		this.anchorPos = null;
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		var world = Mc.world();
		if (world.getRegistryKey() != World.NETHER) {
			return;
		}
		long tick = tickCount();
		switch (this.state) {
			case 0 -> {
				Entity enemy = nearestEnemy();
				if (enemy == null) {
					return;
				}
				BlockPos spot = findAnchorSpot(enemy.getBlockPos());
				if (spot == null) {
					return;
				}
				this.anchorSlot = Inv.findInHotbar(player, s -> s.isOf(Items.RESPAWN_ANCHOR));
				this.glowSlot = Inv.findInHotbar(player, s -> s.isOf(Items.GLOWSTONE));
				if (this.anchorSlot < 0) {
					return;
				}
				this.savedSlot = Inv.selectedSlot(player);
				lookAt(spot);
				Inv.selectSlot(player, this.anchorSlot);
				BlockPos support = spot.down();
				Vec3d hitPos = Vec3d.ofCenter(support).add(0, 0.5, 0);
				Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, support, false));
				this.anchorPos = spot;
				this.state = 2;
				this.lastActionTick = tick;
			}
			case 2 -> {
				if (tick - this.lastActionTick < this.chargeDelay.getValue()) {
					return;
				}
				if (this.anchorPos == null || world.getBlockState(this.anchorPos).getBlock() != Blocks.RESPAWN_ANCHOR) {
					this.state = 0;
					return;
				}
				int charges = world.getBlockState(this.anchorPos).get(RespawnAnchorBlock.CHARGES);
				if (charges >= 4) {
					this.state = 3;
					return;
				}
				if (this.glowSlot < 0 || !player.getInventory().getMainStacks().get(this.glowSlot).isOf(Items.GLOWSTONE)) {
					this.glowSlot = Inv.findInHotbar(player, s -> s.isOf(Items.GLOWSTONE));
					if (this.glowSlot < 0) {
						this.state = 3;
						return;
					}
				}
				lookAt(this.anchorPos);
				Inv.selectSlot(player, this.glowSlot);
				Vec3d hitPos = Vec3d.ofCenter(this.anchorPos);
				Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, this.anchorPos, false));
				this.lastActionTick = tick;
			}
			case 3 -> {
				Entity enemy = nearestEnemy();
				if (enemy == null) {
					return;
				}
				if (this.anchorPos == null || world.getBlockState(this.anchorPos).getBlock() != Blocks.RESPAWN_ANCHOR) {
					this.state = 0;
					return;
				}
				double dist = Vec3d.ofCenter(this.anchorPos).distanceTo(enemy.getSyncedPos());
				double selfDist = Vec3d.ofCenter(this.anchorPos).distanceTo(player.getSyncedPos());
				if (dist <= this.explodeRange.getValue() && selfDist > 3.0) {
					lookAt(this.anchorPos);
					if (this.swapBack.getValue() && this.savedSlot >= 0) {
						Inv.selectSlot(player, this.savedSlot);
					}
					Vec3d hitPos = Vec3d.ofCenter(this.anchorPos);
					Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, this.anchorPos, false));
					this.state = 4;
					this.lastActionTick = tick;
				}
			}
			case 4 -> {
				if (tick - this.lastActionTick > 30) {
					this.state = 0;
					this.anchorPos = null;
				}
			}
			default -> this.state = 0;
		}
	}

	private void lookAt(BlockPos pos) {
		if (!this.aim.getValue()) {
			return;
		}
		var player = Mc.player();
		if (player == null) {
			return;
		}
		Vec3d eye = player.getEyePos();
		Vec3d target = Vec3d.ofCenter(pos);
		player.setYaw(Mc.yawTo(eye, target));
		player.setPitch(Mc.pitchTo(eye, target));
	}

	private Entity nearestEnemy() {
		var player = Mc.player();
		var world = Mc.world();
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
		Entity best = null;
		double bestD = Double.MAX_VALUE;
		for (PlayerEntity p : world.getPlayers()) {
			if (p == player) {
				continue;
			}
			if (friends != null && friends.shouldIgnoreFriends() && io.duskz.client.core.ModuleManager.getInstance().isFriend(p)) {
				continue;
			}
			double d = player.distanceTo(p);
			if (d <= this.range.getValue() && d < bestD) {
				bestD = d;
				best = p;
			}
		}
		return best;
	}

	private BlockPos findAnchorSpot(BlockPos enemyPos) {
		var world = Mc.world();
		BlockPos best = null;
		double bestScore = Double.MAX_VALUE;
		for (int dx = -2; dx <= 2; dx++) {
			for (int dz = -2; dz <= 2; dz++) {
				if (dx == 0 && dz == 0) {
					continue;
				}
				BlockPos spot = enemyPos.add(dx, 0, dz);
				if (!world.getBlockState(spot).isAir()) {
					continue;
				}
				if (world.getBlockState(spot.down()).isAir()) {
					continue;
				}
				double score = Vec3d.ofCenter(spot).squaredDistanceTo(Vec3d.ofCenter(enemyPos));
				if (score < bestScore) {
					bestScore = score;
					best = spot;
				}
			}
		}
		return best;
	}
}
