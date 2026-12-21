package io.duskz.client.module.player;

import net.minecraft.block.Block;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Mines the block type you were looking at when enabled, block after block,
 * within the search radius. From the reference GUI's Player column.
 * Experimental: it simply aims at the nearest matching block and holds attack.
 */
public class BlockBruteforcerModule extends Module {
	private final NumberSetting radius = new NumberSetting("Radius", 2.0, 12.0, 6.0, 0.5);

	private Block targetBlock;
	private BlockPos currentPos;
	private long lastScan;
	private boolean weAttack;

	public BlockBruteforcerModule() {
		super("Block Bruteforcer", "Repeatedly mines the block type you look at on enable.", ModuleCategory.PLAYER);
		addSettings(this.radius);
	}

	@Override
	public void onEnable() {
		var hit = Mc.crosshairBlock();
		this.targetBlock = hit != null && Mc.world() != null
			? Mc.world().getBlockState(hit.getBlockPos()).getBlock() : null;
		this.currentPos = null;
		this.lastScan = 0;
	}

	@Override
	public void onDisable() {
		releaseAttack();
		this.targetBlock = null;
		this.currentPos = null;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null || this.targetBlock == null) {
			return;
		}
		if (this.currentPos != null) {
			var state = Mc.world().getBlockState(this.currentPos);
			if (state.getBlock() != this.targetBlock) {
				this.currentPos = null;
			}
		}
		if (this.currentPos == null && tickCount() - this.lastScan >= 10) {
			this.lastScan = tickCount();
			this.currentPos = findNearest(player.getBlockPos());
		}
		if (this.currentPos == null) {
			releaseAttack();
			return;
		}
		Vec3d target = Vec3d.ofCenter(this.currentPos);
		Vec3d eye = player.getEyePos();
		player.setYaw(Mc.yawTo(eye, target));
		player.setPitch(Mc.pitchTo(eye, target));
		if (!Mc.mc().options.attackKey.isPressed()) {
			Mc.mc().options.attackKey.setPressed(true);
			this.weAttack = true;
		}
	}

	private void releaseAttack() {
		if (this.weAttack) {
			Mc.mc().options.attackKey.setPressed(false);
			this.weAttack = false;
		}
	}

	private BlockPos findNearest(BlockPos center) {
		var world = Mc.world();
		int r = (int) Math.ceil(this.radius.getValue());
		BlockPos best = null;
		double bestD = Double.MAX_VALUE;
		for (int dx = -r; dx <= r; dx++) {
			for (int dy = -r; dy <= r; dy++) {
				for (int dz = -r; dz <= r; dz++) {
					BlockPos pos = center.add(dx, dy, dz);
					if (!world.isChunkLoaded(pos)) {
						continue;
					}
					if (world.getBlockState(pos).getBlock() == this.targetBlock) {
						double d = pos.getSquaredDistance(center);
						if (d < bestD) {
							bestD = d;
							best = pos.toImmutable();
						}
					}
				}
			}
		}
		return best;
	}
}
