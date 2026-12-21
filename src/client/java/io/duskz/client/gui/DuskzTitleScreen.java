package io.duskz.client.gui;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.option.OptionsScreen;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.multiplayer.MultiplayerScreen;
import net.minecraft.client.gui.screen.world.SelectWorldScreen;
import net.minecraft.client.gui.Click;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import io.duskz.client.core.ConfigManager;
import io.duskz.client.core.ModuleManager;

/**
 * DuskZ main menu: cinematic background, left menu, live clock and a
 * paperdoll of your actual Minecraft skin on the right.
 */
public class DuskzTitleScreen extends Screen {
	private static final Identifier BG1 = Identifier.of("duskz", "textures/menu/main_menu.png");
	private static final Identifier BG2 = Identifier.of("duskz", "textures/menu/main_menu_2.png");
	private static final Identifier FALLBACK_SKIN = Identifier.of("duskz", "textures/skin/default.png");

	private static final String[] LABELS = {
		"Singleplayer", "Multiplayer", "Minecraft Realms", "Customize", "Options", "Quit Game"
	};

	private final long openTime = System.currentTimeMillis();
	private Identifier skinTexture;
	private boolean skinTried;

	public DuskzTitleScreen() {
		super(Text.literal("DuskZ Client"));
	}

	@Override
	protected void init() {
		super.init();
	}

	private ConfigManager config() {
		ModuleManager manager = ModuleManager.getInstance();
		return manager == null ? null : manager.getConfig();
	}

	private Identifier backgroundTexture(long now) {
		ConfigManager cfg = config();
		int mode = cfg == null ? 2 : cfg.menuBackground;
		if (mode == 0) {
			return BG1;
		}
		if (mode == 1) {
			return BG2;
		}
		// Auto-cycle every 9 seconds.
		return ((now / 9000) % 2 == 0) ? BG1 : BG2;
	}

	private int accentColor() {
		ConfigManager cfg = config();
		int mode = cfg == null ? 0 : cfg.menuAccent;
		return switch (mode) {
			case 1 -> 0xFF8B5CF6;
			case 2 -> 0xFF06B6D4;
			default -> 0xFF8B5CF6;
		};
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		long now = System.currentTimeMillis();
		drawBackground(context, now);
		drawShade(context);
		drawBranding(context, now);
		drawClock(context);
		drawMenu(context, mouseX, mouseY, now);
		drawPaperdoll(context, now);
		drawFooter(context);
	}

	private void drawBackground(DrawContext context, long now) {
		ConfigManager cfg = config();
		boolean bob = cfg == null || cfg.menuBob;
		double t = now / 1000.0;
		double zoom = bob ? 1.06 + Math.sin(t * 0.11) * 0.025 : 1.06;
		double panX = bob ? Math.sin(t * 0.07) * 14.0 : 0.0;
		double panY = bob ? Math.cos(t * 0.09) * 8.0 : 0.0;
		double texW = 1672.0;
		double texH = 941.0;
		double scale = Math.max(this.width / texW, this.height / texH) * zoom;
		double drawW = texW * scale;
		double drawH = texH * scale;
		double x1 = (this.width - drawW) / 2.0 + panX;
		double y1 = (this.height - drawH) / 2.0 + panY;
		Identifier bg = backgroundTexture(now);
		context.drawTexturedQuad(bg,
			(int) Math.floor(x1), (int) Math.floor(y1), (int) Math.ceil(x1 + drawW), (int) Math.ceil(y1 + drawH),
			0.0f, 1.0f, 0.0f, 1.0f);
	}

	private void drawShade(DrawContext context) {
		int w = this.width;
		int h = this.height;
		// Left gradient for menu readability.
		int shadeW = Math.min(w, 560);
		for (int i = 0; i < shadeW; i += 8) {
			float f = 1.0f - (float) i / shadeW;
			int alpha = (int) (150 * f * f);
			context.fill(i, 0, Math.min(shadeW, i + 8), h, (alpha << 24) | 0x05050A);
		}
		// Bottom vignette.
		for (int i = 0; i < 120; i += 6) {
			float f = (float) i / 120.0f;
			int alpha = (int) (90 * (1.0f - f));
			context.fill(0, h - i - 6, w, h - i, (alpha << 24) | 0x05050A);
		}
	}

	private void drawBranding(DrawContext context, long now) {
		if (this.client == null) {
			return;
		}
		float fade = fadeIn(now, 0);
		int accent = accentColor();
		int cyan = 0xFF06B6D4;
		int x = 44;
		int y = 40;
		var matrices = context.getMatrices();
		// Logo
		matrices.pushMatrix();
		matrices.translate((float) x, (float) y);
		matrices.scale(3.2f, 3.2f);
		context.drawText(this.textRenderer, "DuskZ", 2, 2, Render2D.withAlpha(cyan, fade), false);
		context.drawText(this.textRenderer, "DuskZ", 0, 0, Render2D.withAlpha(0xFFFFFFFF, fade), false);
		matrices.popMatrix();
		int subY = y + 34;
		context.drawText(this.textRenderer, "C L I E N T", x + 3, subY, Render2D.withAlpha(accent, fade), false);
		context.drawText(this.textRenderer, "Minecraft 1.21.11", x + 3, subY + 12, Render2D.withAlpha(0xFFB8BDC9, fade), false);
		context.drawText(this.textRenderer, "v0.4.0", x + 3, subY + 24, Render2D.withAlpha(0xFF7C8494, fade), false);
	}

	private void drawClock(DrawContext context) {
		ConfigManager cfg = config();
		if (cfg != null && !cfg.menuClock) {
			return;
		}
		LocalDateTime now = LocalDateTime.now();
		String time = now.format(DateTimeFormatter.ofPattern("HH:mm:ss"));
		String date = now.format(DateTimeFormatter.ofPattern("EEEE, MMMM d, yyyy", Locale.US));
		var matrices = context.getMatrices();
		matrices.pushMatrix();
		matrices.translate((float) (this.width - 24), 34.0f);
		matrices.scale(1.7f, 1.7f);
		int tw = this.textRenderer.getWidth(time);
		context.drawText(this.textRenderer, time, -tw, 0, 0xFFFFFFFF, true);
		matrices.popMatrix();
		int dw = this.textRenderer.getWidth(date);
		context.drawText(this.textRenderer, date, this.width - 24 - dw, 52, 0xFF9AA3B2, true);
	}

	private int menuX() {
		return 44;
	}

	private int menuY() {
		return (int) (this.height * 0.36);
	}

	private int menuButtonWidth() {
		return 238;
	}

	private int menuButtonHeight() {
		return 30;
	}

	private int menuGap() {
		return 8;
	}

	private void drawMenu(DrawContext context, int mouseX, int mouseY, long now) {
		int accent = accentColor();
		int x = menuX();
		int w = menuButtonWidth();
		int h = menuButtonHeight();
		int y0 = menuY();
		for (int i = 0; i < LABELS.length; i++) {
			float fade = fadeIn(now, i * 70L);
			float slide = (1.0f - fade) * -24.0f;
			int y = y0 + i * (h + this.menuGap());
			boolean hover = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
			int bx = x + (int) slide;
			int bg = hover ? 0xCC1B1B28 : 0x99101019;
			Render2D.roundedRect(context, bx, y, w, h, 8, Render2D.withAlpha(bg, fade));
			if (hover) {
				context.fill(bx, y + 6, bx + 3, y + h - 6, Render2D.withAlpha(accent, fade));
			}
			int textColor = hover ? 0xFFFFFFFF : 0xFFD6DAE3;
			context.drawText(this.textRenderer, LABELS[i], bx + 16, y + (h - 8) / 2, Render2D.withAlpha(textColor, fade), false);
			if (hover) {
				context.drawText(this.textRenderer, "›", bx + w - 16, y + (h - 8) / 2, Render2D.withAlpha(accent, fade), false);
			}
		}
	}

	private void drawPaperdoll(DrawContext context, long now) {
		ConfigManager cfg = config();
		if (cfg != null && !cfg.menuPaperdoll) {
			return;
		}
		Identifier tex = skinTexture();
		if (tex == null) {
			return;
		}
		boolean bob = cfg == null || cfg.menuBob;
		double t = now / 1000.0;
		float bobY = bob ? (float) Math.sin(t * 1.4) * 3.0f : 0.0f;
		int unit = 7;
		int head = 8 * unit;
		int bodyH = 12 * unit;
		int totalH = head + bodyH + 12 * unit;
		int groundY = this.height - 54;
		int topY = groundY - totalH + (int) bobY;
		int centerX = this.width - 170;
		// Shadow
		Render2D.roundedRect(context, centerX - 46, groundY + 4, 92, 10, 5, 0x55000000);
		int x = centerX - head / 2;
		// Legs
		blitSkin(context, tex, x - 4 * unit, topY + head + bodyH, 4 * unit, 12 * unit, 8, 20);
		blitSkin(context, tex, x + 4 * unit, topY + head + bodyH, 4 * unit, 12 * unit, 20, 52);
		// Arms
		blitSkin(context, tex, x - 4 * unit, topY + head, 4 * unit, 12 * unit, 44, 20);
		blitSkin(context, tex, x + 8 * unit, topY + head, 4 * unit, 12 * unit, 36, 52);
		// Body
		blitSkin(context, tex, x, topY + head, 8 * unit, bodyH, 20, 20);
		// Head + hat
		blitSkin(context, tex, x, topY, head, head, 8, 8);
		blitSkin(context, tex, x, topY, head, head, 40, 8);
	}

	private void blitSkin(DrawContext context, Identifier tex, int x, int y, int w, int h, int u, int v) {
		context.drawTexturedQuad(tex, x, y, x + w, y + h, u / 64.0f, (u + w / 7) / 64.0f, v / 64.0f, (v + h / 7) / 64.0f);
	}

	private Identifier skinTexture() {
		if (this.skinTried) {
			return this.skinTexture;
		}
		this.skinTried = true;
		try {
			MinecraftClient client = MinecraftClient.getInstance();
			if (client == null || client.getSession() == null || client.getSkinProvider() == null) {
				return FALLBACK_SKIN;
			}
			com.mojang.authlib.GameProfile profile = new com.mojang.authlib.GameProfile(
				client.getSession().getUuidOrNull(), client.getSession().getUsername());
			var textures = client.getSkinProvider().supplySkinTextures(profile, true).get();
			if (textures != null && textures.body() != null && textures.body().texturePath() != null) {
				this.skinTexture = textures.body().texturePath();
				return this.skinTexture;
			}
		} catch (RuntimeException ignored) {
		}
		this.skinTexture = FALLBACK_SKIN;
		return this.skinTexture;
	}

	private void drawFooter(DrawContext context) {
		String left = "DuskZ Client  •  Right Shift opens the ClickGUI in-game";
		context.drawText(this.textRenderer, left, 16, this.height - 16, 0xFF8A93A3, true);
		String right = "Not affiliated with Mojang or Microsoft.";
		int rw = this.textRenderer.getWidth(right);
		context.drawText(this.textRenderer, right, this.width - 16 - rw, this.height - 16, 0xFF5E6675, true);
	}

	private float fadeIn(long now, long delayMs) {
		float f = (now - this.openTime - delayMs) / 450.0f;
		f = Math.max(0.0f, Math.min(1.0f, f));
		return 1.0f - (1.0f - f) * (1.0f - f);
	}

	public boolean mouseClicked(Click click, boolean doubled) {
		if (click == null || click.button() != 0 || this.client == null) {
			return false;
		}
		double mx = this.client.mouse.getX();
		double my = this.client.mouse.getY();
		int x = menuX();
		int w = menuButtonWidth();
		int h = menuButtonHeight();
		int y0 = menuY();
		for (int i = 0; i < LABELS.length; i++) {
			int y = y0 + i * (h + this.menuGap());
			if (mx >= x && mx < x + w && my >= y && my < y + h) {
				clickButton(i);
				return true;
			}
		}
		return false;
	}

	private void clickButton(int index) {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client == null) {
			return;
		}
		switch (index) {
			case 0 -> client.setScreen(new SelectWorldScreen(this));
			case 1 -> client.setScreen(new MultiplayerScreen(this));
			case 2 -> openRealms(client);
			case 3 -> client.setScreen(new DuskzCustomizeScreen(this));
			case 4 -> client.setScreen(new OptionsScreen(this, client.options));
			case 5 -> client.scheduleStop();
			default -> {
			}
		}
	}

	private void openRealms(MinecraftClient client) {
		try {
			Class<?> clazz = Class.forName("net.minecraft.client.realms.gui.screens.RealmsMainScreen");
			var ctor = clazz.getConstructor(Screen.class);
			client.setScreen((Screen) ctor.newInstance(this));
		} catch (Exception e) {
			client.setScreen(new MultiplayerScreen(this));
		}
	}

	@Override
	public boolean shouldPause() {
		return false;
	}
}
