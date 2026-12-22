package com.duskz.util;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

/**
 * Small drawing helpers so every element of the client shares the same look.
 */
public final class Draw {
	public static final int ACCENT = 0xFFA855F7;
	public static final int ACCENT_SOFT = 0xFFD8B4FE;
	public static final int ACCENT_DARK = 0xFF7C3AED;
	public static final int PANEL = 0x8C0A0612;
	public static final int PANEL_SOLID = 0xF20A0612;
	public static final int PANEL_HEADER = 0xFF150A24;
	public static final int PANEL_ROW_ON = 0xFF2A1247;
	public static final int PANEL_ROW = 0xFF150A24;
	public static final int TEXT = 0xFFF5F0FF;
	public static final int TEXT_DIM = 0xFFB9A7D0;
	public static final int ON = 0xFF7CFFB2;
	public static final int OFF = 0xFF6E5F82;

	public static final int LINE = 14;

	private Draw() {
	}

	/** Translucent panel with a purple accent bar on the left. */
	public static void panel(GuiGraphics graphics, int x, int y, int width, int height) {
		graphics.fill(x, y, x + width, y + height, PANEL);
		graphics.fill(x, y, x + 1, y + height, ACCENT);
	}

	public static void text(GuiGraphics graphics, Font font, String text, int x, int y, int color) {
		graphics.drawString(font, text, x, y, color);
	}

	public static void textRight(GuiGraphics graphics, Font font, String text, int right, int y, int color) {
		graphics.drawString(font, text, right - font.width(text), y, color);
	}

	public static void bar(GuiGraphics graphics, int x, int y, int width, int height, float ratio, int color) {
		graphics.fill(x, y, x + width, y + height, 0x80000000);
		int filled = Math.round(width * Math.max(0.0F, Math.min(1.0F, ratio)));
		if (filled > 0) {
			graphics.fill(x, y, x + filled, y + height, color);
		}
	}
}
