package com.duskz.module.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;

public class KeystrokesModule extends HudModule {
	private static final int KEY_WIDTH = 18;
	private static final int KEY_HEIGHT = 12;
	private static final int GAP = 2;
	private static final int WIDE_KEY = KEY_WIDTH * 3 / 2;

	public KeystrokesModule() {
		super("Keystrokes", "Shows WASD, space, shift and your mouse buttons");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.BOTTOM_LEFT;
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return KEY_WIDTH * 3 + GAP * 2;
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return KEY_HEIGHT * 4 + GAP * 3;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Font font = minecraft.font;

		int rowY = y + KEY_HEIGHT + GAP;
		this.key(graphics, font, x + KEY_WIDTH + GAP, y, KEY_WIDTH, "W", minecraft.options.keyUp.isDown());
		this.key(graphics, font, x, rowY, KEY_WIDTH, "A", minecraft.options.keyLeft.isDown());
		this.key(graphics, font, x + KEY_WIDTH + GAP, rowY, KEY_WIDTH, "S", minecraft.options.keyDown.isDown());
		this.key(graphics, font, x + (KEY_WIDTH + GAP) * 2, rowY, KEY_WIDTH, "D", minecraft.options.keyRight.isDown());

		rowY += KEY_HEIGHT + GAP;
		this.key(graphics, font, x, rowY, WIDE_KEY, "LMB", minecraft.options.keyAttack.isDown());
		this.key(graphics, font, x + WIDE_KEY + GAP, rowY, WIDE_KEY, "RMB", minecraft.options.keyUse.isDown());

		rowY += KEY_HEIGHT + GAP;
		this.key(graphics, font, x, rowY, WIDE_KEY, "SPC", minecraft.options.keyJump.isDown());
		this.key(graphics, font, x + WIDE_KEY + GAP, rowY, WIDE_KEY, "SHF", minecraft.options.keyShift.isDown());
	}

	private void key(GuiGraphics graphics, Font font, int x, int y, int width, String label, boolean pressed) {
		graphics.fill(x, y, x + width, y + KEY_HEIGHT, pressed ? Draw.ACCENT_DARK : Draw.PANEL);

		if (pressed) {
			graphics.fill(x, y, x + width, y + 1, Draw.ACCENT_SOFT);
		}

		Draw.text(graphics, font, label, x + (width - font.width(label)) / 2, y + 2, pressed ? Draw.TEXT : Draw.TEXT_DIM);
	}
}
