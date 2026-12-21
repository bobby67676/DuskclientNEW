package io.duskz.client.module.combat;

import net.minecraft.block.Blocks;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.player.PlayerEntity;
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
 * Automatically places and detonates crystals near the nearest enemy.
 * Ported from Mochi AutoCrystalModule (with safe self-distance checks).
 */
public class AutoCrystalModule extends Module {
	private final NumberSetting placeDelay = new NumberSetting("Place Delay (Ticks)", 0.0, 20.0, 1.0, 1.0);
	private final NumberSetting breakDelay = new NumberSetting("Break Delay (Ticks)", 0.0, 20.0, 0.0, 1.0);
	private final NumberSetting placeRange = new NumberSetting("Place Range", 3.0, 6.0, 4.5, 0.1);
	private final NumberSetting breakRange = new NumberSetting("Break Range", 3.0, 8.0, 6.0, 0.1);
	private final NumberSetting targetRange = new NumberSetting("Target Range", 4.0, 16.0, 12.0, 0.5);
	private final BooleanSetting facePlace = new BooleanSetting("Face Place", false);
	private final NumberSetting minSelfDamageDist = new NumberSetting("Min Self Distance", 2.0, 5.0, 3.0, 0.1);

	private long lastPlaceTick = -100;
	private long lastBreakTick = -100;
	private int crystalSlot = -1;
	private int savedSlot = -1;

	public AutoCrystalModule() {
		super("Auto Crystal", "Automatically places and detonates crystals.", ModuleCategory.COMBAT);
		addSettings(this.placeDelay, this.breakDelay, this.placeRange, this.breakRange, this.targetRange, this.facePlace, this.minSelfDamageDist);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		var world = Mc.world();
		long tick = tickCount();

		Entity enemy = nearestEnemy();
		if (enemy == null) {
			return;
		}

		// Break existing crystals near the enemy first.
		if (tick - this.lastBreakTick >= this.breakDelay.getValue() && player.distanceTo(enemy) <= this.breakRange.floatValue() + 4.0f) {
			EndCrystalEntity crystal = nearestCrystal(enemy.getSyncedPos(), this.breakRange.floatValue());
			if (crystal != null && player.distanceTo(crystal) <= this.breakRange.floatValue()
				&& crystal.getSyncedPos().distanceTo(player.getSyncedPos()) >= this.minSelfDamageDist.getValue()) {
				Inv.attackEntity(player, crystal);
				this.lastBreakTick = tick;
			}
		}

		// Place a new crystal on obsidian/bedrock near the enemy.
		if (tick - this.lastPlaceTick < this.placeDelay.getValue()) {
			return;
		}
		if (this.crystalSlot < 0) {
			this.crystalSlot = Inv.findInHotbar(player, s -> s.isOf(Items.END_CRYSTAL));
		}
		// Refresh if the remembered slot no longer holds crystals.
		if (this.crystalSlot >= 0 && !player.getInventory().getMainStacks().get(this.crystalSlot).isOf(Items.END_CRYSTAL)) {
			this.crystalSlot = Inv.findInHotbar(player, s -> s.isOf(Items.END_CRYSTAL));
		}
		if (this.crystalSlot < 0) {
			return;
		}
		BlockPos base = findPlacementBase(enemy.getBlockPos());
		if (base == null) {
			return;
		}
		Vec3d hitPos = Vec3d.ofCenter(base).add(0, 0.5, 0);
		if (hitPos.distanceTo(player.getEyePos()) > this.placeRange.getValue()) {
			return;
		}
		if (this.savedSlot < 0) {
			this.savedSlot = Inv.selectedSlot(player);
		}
		Inv.selectSlot(player, this.crystalSlot);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, base, false));
		Inv.selectSlot(player, this.savedSlot >= 0 ? this.savedSlot : this.crystalSlot);
		this.savedSlot = -1;
		this.lastPlaceTick = tick;
	}

	private Entity nearestEnemy() {
		var player = Mc.player();
		var world = Mc.world();
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
		Entity best = null;
		double bestDist = Double.MAX_VALUE;
		for (PlayerEntity p : world.getPlayers()) {
			if (p == player) {
				continue;
			}
			if (friends != null && friends.shouldIgnoreFriends() && io.duskz.client.core.ModuleManager.getInstance().isFriend(p)) {
				continue;
			}
			double d = player.distanceTo(p);
			if (d <= this.targetRange.getValue() && d < bestDist) {
				// Face place: only target enemies we can see, or who are very close.
				if (!this.facePlace.getValue() && !Mc.hasLineOfSight(p) && d > 3.0) {
					continue;
				}
				bestDist = d;
				best = p;
			}
		}
		return best;
	}

	private EndCrystalEntity nearestCrystal(Vec3d around, double maxDist) {
		var world = Mc.world();
		EndCrystalEntity best = null;
		double bestDist = maxDist * maxDist;
		for (Entity e : world.getEntities()) {
			if (e instanceof EndCrystalEntity crystal) {
				double d = crystal.getSyncedPos().squaredDistanceTo(around);
				if (d < bestDist) {
					bestDist = d;
					best = crystal;
				}
			}
		}
		return best;
	}

	private BlockPos findPlacementBase(BlockPos enemyPos) {
		var world = Mc.world();
		BlockPos best = null;
		double bestScore = Double.MAX_VALUE;
		for (int dx = -3; dx <= 3; dx++) {
			for (int dy = -1; dy <= 1; dy++) {
				for (int dz = -3; dz <= 3; dz++) {
					BlockPos pos = enemyPos.add(dx, dy, dz);
					var state = world.getBlockState(pos);
					if (state.getBlock() != Blocks.OBSIDIAN && state.getBlock() != Blocks.BEDROCK) {
						continue;
					}
					BlockPos above = pos.up();
					if (!world.getBlockState(above).isAir()) {
						continue;
					}
					double score = pos.getSquaredDistance(enemyPos);
					if (score < bestScore) {
						bestScore = score;
						best = pos;
					}
				}
			}
		}
		return best;
	}
}
