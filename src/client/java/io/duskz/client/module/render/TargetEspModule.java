package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.module.combat.AimAssistModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Animated halo/corner-bracket highlight around the current target. Ported from Mochi TargetESPModule. */
public class TargetEspModule extends Module {
	private final NumberSetting rings = new NumberSetting("Rings", 1.0, 3.0, 1.0, 1.0);
	private final NumberSetting speed = new NumberSetting("Speed", 0.5, 5.0, 2.0, 0.1);
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x06B6D4);
	private final NumberSetting heightOffset = new NumberSetting("Height Offset", 0.0, 1.0, 0.55, 0.05);
	private final io.duskz.client.core.setting.BooleanSetting cornerBrackets = new io.duskz.client.core.setting.BooleanSetting("Corner Brackets", true);

	public TargetEspModule() {
		super("Target ESP", "Animated 3D halo ESP around targets.", ModuleCategory.RENDER);
		addSettings(this.rings, this.speed, this.customColor, this.heightOffset, this.cornerBrackets);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		Entity target = AimAssistModule.getLastTarget();
		if (target == null || !target.isAlive() || target.isRemoved()) {
			target = Mc.crosshairEntity();
		}
		if (!(target instanceof LivingEntity)) {
			return;
		}
		double dist = client.player.distanceTo(target);
		if (dist > 32.0) {
			return;
		}
		int color = this.customColor.getColor();
		double height = target.getBoundingBox().getLengthY();
		double radius = Math.max(target.getBoundingBox().getLengthX(), target.getBoundingBox().getLengthZ()) * 0.75 + 0.25;
		double time = System.currentTimeMillis() / 1000.0 * this.speed.getValue();
		int ringCount = this.rings.intValue();
		for (int ring = 0; ring < ringCount; ring++) {
			double ringY = target.getY() + height * (this.heightOffset.getValue() + ring * 0.12 - ringCount * 0.06);
			double ringR = radius * (1.0 + ring * 0.18);
			int orbs = 10;
			for (int i = 0; i < orbs; i++) {
				double ang = time + (Math.PI * 2.0 * i / orbs) + ring * 0.6;
				Vec3d pos = new Vec3d(
					target.getX() + Math.cos(ang) * ringR,
					ringY + Math.sin(time * 2.0 + i) * 0.05,
					target.getZ() + Math.sin(ang) * ringR);
				Proj.Projected p = Proj.project(pos);
				if (p == null) {
					continue;
				}
				int x = (int) p.x;
				int y = (int) p.y;
				int size = Math.max(2, (int) (10.0 / Math.max(1.0, dist)));
				Render2D.roundedRect(context, x - size / 2, y - size / 2, size, size, size / 2, color);
			}
		}
		if (this.cornerBrackets.getValue()) {
			double[] rect = Proj.projectBox(target.getBoundingBox().expand(0.06));
			if (rect != null) {
				int x1 = (int) rect[0], y1 = (int) rect[1], x2 = (int) rect[2], y2 = (int) rect[3];
				int arm = 8;
				int t = 2;
				// corners
				context.fill(x1, y1, x1 + arm, y1 + t, color);
				context.fill(x1, y1, x1 + t, y1 + arm, color);
				context.fill(x2 - arm, y1, x2, y1 + t, color);
				context.fill(x2 - t, y1, x2, y1 + arm, color);
				context.fill(x1, y2 - t, x1 + arm, y2, color);
				context.fill(x1, y2 - arm, x1 + t, y2, color);
				context.fill(x2 - arm, y2 - t, x2, y2, color);
				context.fill(x2 - t, y2 - arm, x2, y2, color);
			}
		}
	}
}
