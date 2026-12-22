package com.duskz.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.module.ModuleManager;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** Lays out every enabled HUD module around the screen edges. */
public class HudOverlay implements HudElement {
	private static final int MARGIN = 6;
	private static final int GAP = 3;

	@Override
	public void render(GuiGraphics graphics, DeltaTracker deltaTracker) {
		Minecraft minecraft = Minecraft.getInstance();

		if (minecraft.player == null || minecraft.level == null) {
			return;
		}

		for (Anchor anchor : Anchor.values()) {
			boolean right = anchor == Anchor.TOP_RIGHT || anchor == Anchor.BOTTOM_RIGHT;
			boolean bottom = anchor == Anchor.BOTTOM_LEFT || anchor == Anchor.BOTTOM_RIGHT;
			int cursor = bottom ? graphics.guiHeight() - MARGIN : MARGIN;

			for (HudModule module : ModuleManager.getHudModules(anchor)) {
				if (!module.isEnabled()) {
					continue;
				}

				int width = module.getWidth(minecraft);
				int height = module.getHeight(minecraft);
				int x = right ? graphics.guiWidth() - MARGIN - width : MARGIN;
				int y = bottom ? cursor - height : cursor;

				module.render(graphics, minecraft, x, y);
				cursor += bottom ? -(height + GAP) : height + GAP;
			}
		}
	}
}
