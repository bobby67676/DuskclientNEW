package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.mob.HostileEntity;
import net.minecraft.entity.passive.AmbientEntity;
import net.minecraft.entity.passive.AnimalEntity;
import net.minecraft.entity.player.PlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Bracket ESP for players, passives and hostiles. Ported from Mochi OutlineESPModule. */
public class OutlineEspModule extends Module {
	private final ModeSetting colorMode = new ModeSetting("Color Mode", "Custom", "Custom", "Team", "Distance");
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x06B6D4);
	private final BooleanSetting showSelf = new BooleanSetting("Show Self", false);
	private final BooleanSetting teamCheck = new BooleanSetting("Team Check", true);
	private final BooleanSetting showPassives = new BooleanSetting("Show Passives", false);
	private final BooleanSetting showHostiles = new BooleanSetting("Show Hostiles", true);
	private final BooleanSetting highlightBrackets = new BooleanSetting("Highlight Brackets", true);
	private final NumberSetting bracketAlpha = new NumberSetting("Bracket Alpha", 0.1, 1.0, 0.9, 0.05);
	private final NumberSetting range = new NumberSetting("Range", 8.0, 128.0, 48.0, 4.0);

	public OutlineEspModule() {
		super("Outline ESP", "Bracket outlines for entities.", ModuleCategory.RENDER);
		addSettings(this.colorMode, this.customColor, this.showSelf, this.teamCheck,
			this.showPassives, this.showHostiles, this.highlightBrackets, this.bracketAlpha, this.range);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		for (Entity e : client.world.getEntities()) {
			if (!(e instanceof LivingEntity)) {
				continue;
			}
			boolean isSelf = e == client.player;
			if (isSelf && !this.showSelf.getValue()) {
				continue;
			}
			boolean player = e instanceof PlayerEntity;
			boolean hostile = e instanceof HostileEntity;
			boolean passive = e instanceof AnimalEntity || e instanceof AmbientEntity;
			if (!player && !hostile && !passive) {
				continue;
			}
			if (hostile && !this.showHostiles.getValue()) {
				continue;
			}
			if (passive && !this.showPassives.getValue()) {
				continue;
			}
			double dist = client.player.distanceTo(e);
			if (dist > this.range.getValue()) {
				continue;
			}
			if (player && !isSelf && this.teamCheck.getValue() && this.colorMode.is("Team")) {
				var myTeam = client.player.getScoreboardTeam();
				var theirTeam = e.getScoreboardTeam();
				if (myTeam != null && myTeam == theirTeam) {
					continue;
				}
			}
			int color;
			if (this.colorMode.is("Distance")) {
				float f = (float) Math.max(0.0, 1.0 - dist / this.range.getValue());
				color = (int) (0xFF0000 + f * 0x00FF00);
			} else if (hostile) {
				color = 0xFFFF4444;
			} else if (passive) {
				color = 0xFF44FF88;
			} else {
				color = this.customColor.getColor();
			}
			double[] rect = Proj.projectBox(e.getBoundingBox().expand(0.04));
			if (rect == null) {
				continue;
			}
			int x1 = (int) rect[0], y1 = (int) rect[1], x2 = (int) rect[2], y2 = (int) rect[3];
			if (x2 - x1 < 2 || y2 - y1 < 3) {
				continue;
			}
			int alpha = (int) (this.bracketAlpha.getValue() * 255);
			int c = (alpha << 24) | (color & 0x00FFFFFF);
			if (this.highlightBrackets.getValue()) {
				int arm = 7;
				int t = 2;
				context.fill(x1, y1, x1 + arm, y1 + t, c);
				context.fill(x1, y1, x1 + t, y1 + arm, c);
				context.fill(x2 - arm, y1, x2, y1 + t, c);
				context.fill(x2 - t, y1, x2, y1 + arm, c);
				context.fill(x1, y2 - t, x1 + arm, y2, c);
				context.fill(x1, y2 - arm, x1 + t, y2, c);
				context.fill(x2 - arm, y2 - t, x2, y2, c);
				context.fill(x2 - t, y2 - arm, x2, y2, c);
			} else {
				context.fill(x1, y1, x2, y1 + 1, c);
				context.fill(x1, y2 - 1, x2, y2, c);
				context.fill(x1, y1, x1 + 1, y2, c);
				context.fill(x2 - 1, y1, x2, y2, c);
			}
		}
	}
}
