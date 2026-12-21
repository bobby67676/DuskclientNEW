package io.duskz.client.module.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/**
 * Marks dark spawnable blocks (low light) around the player.
 * Ported from Anubis LightEspModule.
 */
public class LightEspModule extends Module {
	private final NumberSetting range = new NumberSetting("Range", 6.0, 24.0, 16.0, 1.0);
	private final NumberSetting maxLight = new NumberSetting("Max Light", 0.0, 15.0, 7.0, 1.0);

	private final List<BlockPos> spots = new ArrayList<>();
	private long lastScan;

	public LightEspModule() {
		super("Light ESP", "Highlights blocks where monsters can spawn (low light).", ModuleCategory.RENDER);
		addSettings(this.range, this.maxLight);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame() || tickCount() - this.lastScan < 40) {
			return;
		}
		this.lastScan = tickCount();
		this.spots.clear();
		var player = Mc.player();
		var world = Mc.world();
		int r = this.range.intValue();
		BlockPos center = player.getBlockPos();
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				for (int dy = -8; dy <= 8; dy++) {
					BlockPos pos = center.add(dx, dy, dz);
					if (!world.isChunkLoaded(pos)) {
						continue;
					}
					var state = world.getBlockState(pos);
					if (!state.isSolidBlock(world, pos)) {
						continue;
					}
					BlockPos above = pos.up();
					var aboveState = world.getBlockState(above);
					if (!aboveState.isAir() && !aboveState.isReplaceable()) {
						continue;
					}
					int light = world.getLightLevel(above);
					if (light <= this.maxLight.getValue()) {
						this.spots.add(pos.toImmutable());
					}
				}
			}
		}
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		for (BlockPos pos : this.spots) {
			int light = client.world.getLightLevel(pos.up());
			int color = light <= 3 ? 0xFFFF4444 : light <= 7 ? 0xFFFFAA00 : 0xFFFFEE55;
			Proj.Projected p = Proj.project(Vec3d.ofCenter(pos).add(0, 0.5, 0));
			if (p == null) {
				continue;
			}
			int x = (int) p.x;
			int y = (int) p.y;
			context.fill(x - 4, y - 1, x + 5, y, color);
			context.fill(x, y - 4, x + 1, y + 5, color);
		}
	}
}
