package io.duskz.client.module.render;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Expanding rings at your feet when you jump. Ported from Mochi JumpCirclesModule. */
public class JumpCirclesModule extends Module {
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x8B5CF6);
	private final NumberSetting durationMs = new NumberSetting("Duration (ms)", 200.0, 2000.0, 700.0, 50.0);
	private final NumberSetting maxRadius = new NumberSetting("Max Radius", 0.5, 4.0, 2.2, 0.1);

	private static final class Circle {
		final double x, y, z;
		final long born;

		Circle(double x, double y, double z, long born) {
			this.x = x;
			this.y = y;
			this.z = z;
			this.born = born;
		}
	}

	private final List<Circle> circles = new ArrayList<>();
	private boolean wasOnGround = true;

	public JumpCirclesModule() {
		super("Jump Circles", "Draws rings where you jump.", ModuleCategory.RENDER);
		addSettings(this.customColor, this.durationMs, this.maxRadius);
	}

	@Override
	public void onTick() {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		boolean onGround = client.player.isOnGround();
		if (this.wasOnGround && !onGround && client.player.getVelocity().y > 0.08) {
			this.circles.add(new Circle(client.player.getX(), client.player.getY() + 0.05, client.player.getZ(), System.currentTimeMillis()));
		}
		this.wasOnGround = onGround;
		this.circles.removeIf(c -> System.currentTimeMillis() - c.born > this.durationMs.getValue());
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		if (this.circles.isEmpty()) {
			return;
		}
		long now = System.currentTimeMillis();
		float dur = (float) this.durationMs.getValue();
		int colorBase = this.customColor.getColor();
		Iterator<Circle> it = this.circles.iterator();
		while (it.hasNext()) {
			Circle c = it.next();
			float f = (now - c.born) / dur;
			if (f >= 1.0f) {
				it.remove();
				continue;
			}
			double radius = 0.4 + f * this.maxRadius.getValue();
			int alpha = (int) ((1.0f - f) * 220);
			int color = (alpha << 24) | (colorBase & 0x00FFFFFF);
			int points = 20;
			for (int i = 0; i < points; i++) {
				double ang = Math.PI * 2.0 * i / points;
				Vec3d pos = new Vec3d(c.x + Math.cos(ang) * radius, c.y, c.z + Math.sin(ang) * radius);
				Proj.Projected p = Proj.project(pos);
				if (p == null) {
					continue;
				}
				Render2D.roundedRect(context, (int) p.x - 1, (int) p.y - 1, 3, 3, 1, color);
			}
		}
	}
}
