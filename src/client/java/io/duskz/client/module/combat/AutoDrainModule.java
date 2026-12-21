package io.duskz.client.module.combat;

import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.fluid.FluidState;
import net.minecraft.fluid.Fluids;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;
import io.duskz.client.util.SilentRot;

/**
 * Flicks your aim at the nearest water/lava source within range and FOV
 * (for bucket-draining water/lava away from fights). Ported from Mochi AutoDrainModule.
 */
public class AutoDrainModule extends Module {
	private final NumberSetting radius = new NumberSetting("Radius", 1.0, 12.0, 5.0, 0.5);
	private final NumberSetting fov = new NumberSetting("FOV", 10.0, 360.0, 120.0, 5.0);
	private final BooleanSetting targetWater = new BooleanSetting("Target Water", true);
	private final BooleanSetting targetLava = new BooleanSetting("Target Lava", true);
	private final NumberSetting flickSpeed = new NumberSetting("Flick Speed", 0.1, 1.0, 0.6, 0.05);
	private final BooleanSetting silentRotation = new BooleanSetting("Silent Rotation", true);
	private final BooleanSetting preAim = new BooleanSetting("Pre Aim", true);

	public AutoDrainModule() {
		super("Auto Drain", "Aims at nearby water and lava to drain them.", ModuleCategory.COMBAT);
		addSettings(this.radius, this.fov, this.targetWater, this.targetLava, this.flickSpeed, this.silentRotation, this.preAim);
	}

	@Override
	public void onDisable() {
		SilentRot.clear();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null || Mc.world() == null) {
			return;
		}
		Vec3d target = findFluid(player);
		if (target == null) {
			if (!this.preAim.getValue()) {
				SilentRot.clear();
			}
			return;
		}
		float yaw = Mc.yawTo(player.getEyePos(), target);
		float pitch = Mc.pitchTo(player.getEyePos(), target);
		if (this.silentRotation.getValue()) {
			SilentRot.set(yaw, pitch, tickCount());
		} else {
			float k = this.flickSpeed.floatValue();
			player.setYaw(player.getYaw() + Mc.angleDiff(player.getYaw(), yaw) * k);
			player.setPitch(player.getPitch() + (pitch - player.getPitch()) * k);
		}
	}

	private Vec3d findFluid(ClientPlayerEntity player) {
		int r = (int) Math.ceil(this.radius.getValue());
		BlockPos center = player.getBlockPos();
		Vec3d look = player.getRotationVec(1.0f);
		Vec3d best = null;
		double bestDist = Double.MAX_VALUE;
		for (int dx = -r; dx <= r; dx++) {
			for (int dy = -2; dy <= 2; dy++) {
				for (int dz = -r; dz <= r; dz++) {
					BlockPos pos = center.add(dx, dy, dz);
					if (!Mc.world().isChunkLoaded(pos)) {
						continue;
					}
					BlockState state = Mc.world().getBlockState(pos);
					FluidState fluid = state.getFluidState();
					boolean match = (this.targetWater.getValue() && fluid.isOf(Fluids.WATER))
						|| (this.targetLava.getValue() && fluid.isOf(Fluids.LAVA));
					if (!match || fluid.getLevel() != 0 && !fluid.isSource()) {
						continue;
					}
					Vec3d to = Vec3d.ofCenter(pos).subtract(player.getEyePos());
					double dist = to.length();
					if (dist > this.radius.getValue()) {
						continue;
					}
					double dot = to.normalize().dotProduct(look);
					double angle = Math.toDegrees(Math.acos(Math.max(-1.0, Math.min(1.0, dot))));
					if (angle > this.fov.getValue() / 2.0) {
						continue;
					}
					if (dist < bestDist) {
						bestDist = dist;
						best = Vec3d.ofCenter(pos);
					}
				}
			}
		}
		return best;
	}
}
