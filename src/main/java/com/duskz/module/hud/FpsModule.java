package com.duskz.module.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class FpsModule extends HudModule {
	public FpsModule() {
		super("FPS", "Shows your current frame rate");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.TOP_LEFT;
	}

	private String value(Minecraft minecraft) {
		return Integer.toString(minecraft.getWindow().getFramerate());
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return minecraft.font.width("FPS") + minecraft.font.width(this.value(minecraft)) + 18;
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return Draw.LINE;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Draw.panel(graphics, x, y, this.getWidth(minecraft), this.getHeight(minecraft));
		Draw.text(graphics, minecraft.font, "FPS", x + 6, y + 3, Draw.ACCENT);
		Draw.textRight(graphics, minecraft.font, this.value(minecraft), x + this.getWidth(minecraft) - 6, y + 3, Draw.TEXT);
	}
}
