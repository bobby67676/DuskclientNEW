package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.item.Items;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Shows the projectile trajectory path for pearls/thrown items/bows. Ported from Mochi TrajectoriesModule. */
public class TrajectoriesModule extends Module {
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0xFFFFFF);
	private final BooleanSetting showLanding = new BooleanSetting("Show Landing Point", true);
	private final NumberSetting pointSize = new NumberSetting("Point Size", 1.0, 6.0, 2.0, 0.5);
	private final NumberSetting maxPoints = new NumberSetting("Max Points", 20.0, 200.0, 80.0, 5.0);

	public TrajectoriesModule() {
		super("Trajectories", "Shows projectile trajectory path.", ModuleCategory.RENDER);
		addSettings(this.customColor, this.showLanding, this.pointSize, this.maxPoints);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		var held = client.player.getMainHandStack();
		if (held.isEmpty()) {
			held = client.player.getOffHandStack();
		}
		double speed;
		double gravity;
		if (held.isOf(Items.BOW)) {
			if (!client.player.isUsingItem()) {
				return;
			}
			int useTicks = client.player.getItemUseTime();
			float power = Math.min(1.0f, (useTicks / 20.0f + 1.0f) * 0.25f);
			speed = 0.5 + power * 2.5;
			gravity = 0.05;
		} else if (held.isOf(Items.ENDER_PEARL) || held.isOf(Items.SNOWBALL) || held.isOf(Items.EGG)) {
			speed = 1.5;
			gravity = 0.03;
		} else if (held.isOf(Items.EXPERIENCE_BOTTLE)) {
			speed = 1.5;
			gravity = 0.07;
		} else {
			return;
		}

		Vec3d look = client.player.getRotationVec(1.0f);
		Vec3d pos = client.player.getEyePos().add(look.multiply(0.4));
		Vec3d vel = look.multiply(speed);
		int color = this.customColor.getColor(210);
		int size = Math.max(1, this.pointSize.intValue());
		int points = 0;
		Vec3d last = pos;
		for (int i = 0; i < this.maxPoints.intValue() * 3 && points < this.maxPoints.intValue(); i++) {
			vel = vel.add(0, -gravity, 0).multiply(0.99);
			pos = pos.add(vel);
			BlockPos bp = BlockPos.ofFloored(pos);
			boolean solid = !client.world.isChunkLoaded(bp) || client.world.getBlockState(bp).isSolidBlock(client.world, bp);
			if (solid) {
				if (this.showLanding.getValue()) {
					Proj.Projected lp = Proj.project(pos);
					if (lp != null) {
						int x = (int) lp.x;
						int y = (int) lp.y;
						int s = size + 2;
						context.fill(x - s, y - 1, x + s + 1, y, color);
						context.fill(x, y - s, x + 1, y + s + 1, color);
					}
				}
				break;
			}
			if (i % 3 == 0) {
				Proj.Projected p = Proj.project(pos);
				if (p != null) {
					Render2D.roundedRect(context, (int) p.x - size / 2, (int) p.y - size / 2, size, size, size / 2, color);
					points++;
				}
			}
			last = pos;
		}
	}
}
