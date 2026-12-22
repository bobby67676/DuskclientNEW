package com.duskz.module.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class CoordinatesModule extends HudModule {
	public CoordinatesModule() {
		super("Coordinates", "Shows your block coordinates");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.TOP_LEFT;
	}

	private String value(Minecraft minecraft) {
		if (minecraft.player == null) {
			return "0 0 0";
		}

		return minecraft.player.getBlockX() + " " + minecraft.player.getBlockY() + " " + minecraft.player.getBlockZ();
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return minecraft.font.width("XYZ") + minecraft.font.width(this.value(minecraft)) + 18;
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return Draw.LINE;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Draw.panel(graphics, x, y, this.getWidth(minecraft), this.getHeight(minecraft));
		Draw.text(graphics, minecraft.font, "XYZ", x + 6, y + 3, Draw.ACCENT);
		Draw.textRight(graphics, minecraft.font, this.value(minecraft), x + this.getWidth(minecraft) - 6, y + 3, Draw.TEXT);
	}
}
