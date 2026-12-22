package com.duskz.module;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

/** A module that draws something on the in game HUD. */
public abstract class HudModule extends Module {
	protected HudModule(String name, String description) {
		super(name, description);
	}

	public abstract Anchor getAnchor();

	public abstract int getWidth(Minecraft minecraft);

	public abstract int getHeight(Minecraft minecraft);

	public abstract void render(GuiGraphics graphics, Minecraft minecraft, int x, int y);
}
