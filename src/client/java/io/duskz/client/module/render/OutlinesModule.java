package io.duskz.client.module.render;

import io.duskz.client.gui.Render2D;

import java.util.HashSet;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Glowing outlines (or boxes) on targeted entities. Ported from Mochi OutlinesModule. */
public class OutlinesModule extends Module {
	private final ModeSetting target = new ModeSetting("Target", "Players", "Players", "Mobs", "All");
	private final BooleanSetting self = new BooleanSetting("Self", false);
	private final ModeSetting mode = new ModeSetting("Mode", "Glowing", "Glowing", "Box");
	private final ColorSetting outlineColor = new ColorSetting("Outline Color", 0x8B5CF6);
	private final ColorSetting gradientColor2 = new ColorSetting("Gradient Color 2", 0x06B6D4);

	private final Set<Entity> glowing = new HashSet<>();

	public OutlinesModule() {
		super("Outlines", "Glowing outlines on entities.", ModuleCategory.RENDER);
		addSettings(this.target, this.self, this.mode, this.outlineColor, this.gradientColor2);
	}

	@Override
	public void onDisable() {
		for (Entity e : this.glowing) {
			e.setGlowing(false);
		}
		this.glowing.clear();
	}

	@Override
	public void onTick() {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		Set<Entity> next = new HashSet<>();
		if (this.mode.is("Glowing")) {
			for (Entity e : client.world.getEntities()) {
				if (matches(e, client.player)) {
					next.add(e);
					e.setGlowing(true);
				}
			}
		}
		for (Entity e : this.glowing) {
			if (!next.contains(e)) {
				e.setGlowing(false);
			}
		}
		this.glowing.clear();
		this.glowing.addAll(next);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		if (!this.mode.is("Box")) {
			return;
		}
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		int c1 = this.outlineColor.getColor();
		int c2 = this.gradientColor2.getColor();
		for (Entity e : client.world.getEntities()) {
			if (!matches(e, client.player)) {
				continue;
			}
			double[] rect = Proj.projectBox(e.getBoundingBox());
			if (rect == null) {
				continue;
			}
			int x1 = (int) rect[0], y1 = (int) rect[1], x2 = (int) rect[2], y2 = (int) rect[3];
			int top = Render2D.lerpColor(c1, c2, 0.0f);
			int bottom = Render2D.lerpColor(c1, c2, 1.0f);
			drawGradientRect(context, x1, y1, x2, y2, top, bottom);
		}
	}

	private boolean matches(Entity e, PlayerEntity selfPlayer) {
		if (!(e instanceof LivingEntity)) {
			return false;
		}
		if (e == selfPlayer) {
			return this.self.getValue();
		}
		return switch (this.target.getValue()) {
			case "Mobs" -> !(e instanceof PlayerEntity);
			case "All" -> true;
			default -> e instanceof PlayerEntity;
		};
	}

	private void drawGradientRect(DrawContext context, int x1, int y1, int x2, int y2, int top, int bottom) {
		if (y2 <= y1) {
			return;
		}
		context.fill(x1, y1, x2, y1 + 1, top);
		context.fill(x1, y2 - 1, x2, y2, bottom);
		context.fill(x1, y1, x1 + 1, y2, Render2D.lerpColor(top, bottom, 0.5f));
		context.fill(x2 - 1, y1, x2, y2, Render2D.lerpColor(top, bottom, 0.5f));
	}
}
