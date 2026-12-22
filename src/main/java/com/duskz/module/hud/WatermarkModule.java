package com.duskz.module.hud;

import com.duskz.DuskZClient;
import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class WatermarkModule extends HudModule {
	public WatermarkModule() {
		super("Watermark", "Shows the DuskZ Client logo on screen");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.TOP_LEFT;
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return minecraft.font.width("DuskZ") + minecraft.font.width(" " + DuskZClient.VERSION) + 14;
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return Draw.LINE;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Draw.panel(graphics, x, y, this.getWidth(minecraft), this.getHeight(minecraft));
		Draw.text(graphics, minecraft.font, "DuskZ", x + 6, y + 3, Draw.ACCENT);
		Draw.text(graphics, minecraft.font, DuskZClient.VERSION, x + 6 + minecraft.font.width("DuskZ") + 4, y + 3, Draw.TEXT_DIM);
	}
}
