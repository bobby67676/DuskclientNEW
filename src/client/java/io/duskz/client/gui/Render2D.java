package io.duskz.client.gui;

import net.minecraft.client.gui.DrawContext;

/** 2D drawing helpers for the ClickGUI/HUD (rounded panels, gradients, switches). */
public final class Render2D {
	private Render2D() {
	}

	public static int withAlpha(int argb, float alpha) {
		int a = (int) (Math.max(0.0f, Math.min(1.0f, alpha)) * 255.0f);
		return (a << 24) | (argb & 0x00FFFFFF);
	}

	public static int lerpColor(int c1, int c2, float t) {
		float f = Math.max(0.0f, Math.min(1.0f, t));
		int r = (int) (((c1 >> 16) & 0xFF) + (((c2 >> 16) & 0xFF) - ((c1 >> 16) & 0xFF)) * f);
		int g = (int) (((c1 >> 8) & 0xFF) + (((c2 >> 8) & 0xFF) - ((c1 >> 8) & 0xFF)) * f);
		int b = (int) ((c1 & 0xFF) + ((c2 & 0xFF) - (c1 & 0xFF)) * f);
		int a = (int) (((c1 >> 24) & 0xFF) + (((c2 >> 24) & 0xFF) - ((c1 >> 24) & 0xFF)) * f);
		return (a << 24) | (r << 16) | (g << 8) | b;
	}

	private static int cornerInset(int dy, int radius) {
		if (radius <= 0 || dy >= radius) {
			return 0;
		}
		double d = radius - 1 - dy;
		double inside = Math.sqrt(Math.max(0.0, radius * radius - d * d));
		return (int) Math.round(radius - inside);
	}

	/** Filled rounded rectangle (scanline approximation, cheap and crisp at GUI scale). */
	public static void roundedRect(DrawContext context, int x, int y, int w, int h, int radius, int color) {
		if (w <= 0 || h <= 0) {
			return;
		}
		int r = Math.max(0, Math.min(radius, Math.min(w, h) / 2));
		for (int row = 0; row < h; row++) {
			int inset;
			if (row < r) {
				inset = cornerInset(row, r);
			} else if (row >= h - r) {
				inset = cornerInset(h - 1 - row, r);
			} else {
				inset = 0;
			}
			if (inset * 2 >= w) {
				inset = Math.max(0, (w - 1) / 2);
			}
			context.fill(x + inset, y + row, x + w - inset, y + row + 1, color);
		}
	}

	/** Rounded rectangle border drawn as four inset scanline frames. */
	public static void roundedBorder(DrawContext context, int x, int y, int w, int h, int radius, int color) {
		roundedRect(context, x, y, w, h, radius, color);
	}

	public static void gradientH(DrawContext context, int x, int y, int w, int h, int radius, int c1, int c2) {
		if (w <= 0 || h <= 0) {
			return;
		}
		int step = 2;
		for (int sx = 0; sx < w; sx += step) {
			int sw = Math.min(step, w - sx);
			int color = lerpColor(c1, c2, w <= 1 ? 0.0f : (float) sx / (float) (w - 1));
			roundedRect(context, x + sx, y, sw, h, radius, color);
		}
	}

	public static void gradientV(DrawContext context, int x, int y, int w, int h, int cTop, int cBottom) {
		if (w <= 0 || h <= 0) {
			return;
		}
		int step = 2;
		for (int sy = 0; sy < h; sy += step) {
			int sh = Math.min(step, h - sy);
			int color = lerpColor(cTop, cBottom, h <= 1 ? 0.0f : (float) sy / (float) (h - 1));
			context.fill(x, y + sy, x + w, y + sy + sh, color);
		}
	}

	/** Toggle switch: track + sliding knob. t = 0 off, 1 on. */
	public static void toggleSwitch(DrawContext context, int x, int y, int w, int h, float t, boolean dark) {
		int trackOff = dark ? 0xFF2A2A33 : 0xFFC9C9D1;
		int trackOn = 0xFF8B5CF6;
		int track = lerpColor(trackOff, trackOn, t);
		roundedRect(context, x, y, w, h, h / 2, track);
		int knobSize = h - 4;
		int knobX = x + 2 + (int) ((w - knobSize - 4) * t);
		roundedRect(context, knobX, y + 2, knobSize, knobSize, knobSize / 2, 0xFFFFFFFF);
	}

	/** Six-dot grip icon drawn next to module names (like the reference GUI). */
	public static void gripDots(DrawContext context, int x, int y, int color) {
		for (int row = 0; row < 3; row++) {
			for (int col = 0; col < 2; col++) {
				context.fill(x + col * 4, y + row * 4, x + col * 4 + 2, y + row * 4 + 2, color);
			}
		}
	}
}
