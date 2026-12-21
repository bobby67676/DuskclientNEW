package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.module.combat.AimAssistModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Shows the Aim Assist target and aim line from the crosshair. From the reference GUI's Render column. */
public class AimVisualizerModule extends Module {
	private final BooleanSetting showLine = new BooleanSetting("Show Line", true);
	private final BooleanSetting showBox = new BooleanSetting("Show Target Box", true);
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x06B6D4);

	public AimVisualizerModule() {
		super("Aim Visualizer", "Shows the aim target and line from your crosshair.", ModuleCategory.RENDER);
		addSettings(this.showLine, this.showBox, this.customColor);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		Entity target = AimAssistModule.getLastTarget();
		if (target == null || !target.isAlive() || target.isRemoved()) {
			return;
		}
		int color = this.customColor.getColor();
		if (this.showBox.getValue()) {
			double[] rect = Proj.projectBox(target.getBoundingBox().expand(0.05));
			if (rect != null) {
				int x1 = (int) rect[0], y1 = (int) rect[1], x2 = (int) rect[2], y2 = (int) rect[3];
				context.fill(x1, y1, x2, y1 + 1, color);
				context.fill(x1, y2 - 1, x2, y2, color);
				context.fill(x1, y1, x1 + 1, y2, color);
				context.fill(x2 - 1, y1, x2, y2, color);
			}
		}
		Vec3d aimPoint = AimAssistModule.getLastAimPoint();
		if (this.showLine.getValue() && aimPoint != null) {
			Proj.Projected p = Proj.project(aimPoint);
			if (p != null) {
				int cx = client.getWindow().getScaledWidth() / 2;
				int cy = client.getWindow().getScaledHeight() / 2;
				double dx = p.x - cx;
				double dy = p.y - cy;
				double len = Math.sqrt(dx * dx + dy * dy);
				if (len > 4) {
					float angle = (float) Math.atan2(dy, dx);
					var matrices = context.getMatrices();
					matrices.pushMatrix();
					matrices.translate((float) cx, (float) cy);
					matrices.rotate(angle);
					context.fill(0, 0, (int) len, 1, color);
					matrices.popMatrix();
				}
				int x = (int) p.x;
				int y = (int) p.y;
				Render2D.roundedRect(context, x - 3, y - 3, 6, 6, 3, color);
			}
		}
	}
}
