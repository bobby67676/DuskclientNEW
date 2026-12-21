package io.duskz.client.gui;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.text.Text;
import io.duskz.client.core.ConfigManager;
import io.duskz.client.core.ModuleManager;

/** Main-menu customization: background, accent, clock, paperdoll, motion. */
public class DuskzCustomizeScreen extends Screen {
	private final Screen parent;

	public DuskzCustomizeScreen(Screen parent) {
		super(Text.literal("Customize DuskZ"));
		this.parent = parent;
	}

	private ConfigManager config() {
		ModuleManager manager = ModuleManager.getInstance();
		return manager == null ? null : manager.getConfig();
	}

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		context.fill(0, 0, this.width, this.height, 0xE605050A);
		int cx = this.width / 2;
		int top = (int) (this.height * 0.18);

		var matrices = context.getMatrices();
		matrices.pushMatrix();
		matrices.translate((float) cx, (float) top);
		matrices.scale(1.8f, 1.8f);
		String title = "Customize";
		context.drawText(this.textRenderer, title, -this.textRenderer.getWidth(title) / 2, 0, 0xFFFFFFFF, false);
		matrices.popMatrix();

		int x = cx - 170;
		int w = 340;
		int y = top + 56;
		y = row(context, x, y, w, "Background", backgroundName(), mouseX, mouseY, 0);
		y = row(context, x, y, w, "Accent", accentName(), mouseX, mouseY, 1);
		y = toggleRow(context, x, y, w, "Real-time clock", cfgMenuClock(), mouseX, mouseY, 2);
		y = toggleRow(context, x, y, w, "Skin paperdoll", cfgMenuPaperdoll(), mouseX, mouseY, 3);
		y = toggleRow(context, x, y, w, "Background motion", cfgMenuBob(), mouseX, mouseY, 4);

		// Back button
		int bw = 180;
		int bx = cx - bw / 2;
		int by = y + 18;
		boolean hover = mouseX >= bx && mouseX < bx + bw && mouseY >= by && mouseY < by + 28;
		Render2D.roundedRect(context, bx, by, bw, 28, 8, hover ? 0xFF23232F : 0xFF14141D);
		String back = "Back";
		context.drawText(this.textRenderer, back, cx - this.textRenderer.getWidth(back) / 2, by + 10, 0xFFFFFFFF, false);

		context.fill(cx - w / 2, by + 44, cx + w / 2, by + 45, 0xFF2A2A38);
		String note = "Changes save automatically.";
		context.drawText(this.textRenderer, note, cx - this.textRenderer.getWidth(note) / 2, by + 52, 0xFF8A93A3, false);
	}

	private String backgroundName() {
		ConfigManager cfg = config();
		return switch (cfg == null ? 2 : cfg.menuBackground) {
			case 0 -> "Highway";
			case 1 -> "Garage";
			default -> "Auto cycle";
		};
	}

	private String accentName() {
		ConfigManager cfg = config();
		return switch (cfg == null ? 0 : cfg.menuAccent) {
			case 1 -> "Purple";
			case 2 -> "Cyan";
			default -> "Purple / Cyan";
		};
	}

	private boolean cfgMenuClock() {
		ConfigManager cfg = config();
		return cfg == null || cfg.menuClock;
	}

	private boolean cfgMenuPaperdoll() {
		ConfigManager cfg = config();
		return cfg == null || cfg.menuPaperdoll;
	}

	private boolean cfgMenuBob() {
		ConfigManager cfg = config();
		return cfg == null || cfg.menuBob;
	}

	private int row(DrawContext context, int x, int y, int w, String label, String value, int mouseX, int mouseY, int index) {
		int h = 34;
		boolean hover = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
		Render2D.roundedRect(context, x, y, w, h, 9, hover ? 0xFF171722 : 0xFF101018);
		context.drawText(this.textRenderer, label, x + 14, y + 13, 0xFFFFFFFF, false);
		int vw = this.textRenderer.getWidth(value);
		context.drawText(this.textRenderer, value, x + w - 34 - vw, y + 13, 0xFF06B6D4, false);
		context.drawText(this.textRenderer, "›", x + w - 22, y + 13, 0xFF8A93A3, false);
		return y + h + 8;
	}

	private int toggleRow(DrawContext context, int x, int y, int w, String label, boolean on, int mouseX, int mouseY, int index) {
		int h = 34;
		boolean hover = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + h;
		Render2D.roundedRect(context, x, y, w, h, 9, hover ? 0xFF171722 : 0xFF101018);
		context.drawText(this.textRenderer, label, x + 14, y + 13, 0xFFFFFFFF, false);
		Render2D.toggleSwitch(context, x + w - 46, y + 8, 32, 18, on ? 1.0f : 0.0f, false);
		return y + h + 8;
	}

	public boolean mouseClicked(MouseButtonEvent event, boolean doubled) {
		if (event == null || event.buttonInfo() == null || event.buttonInfo().button() != 0) {
			return false;
		}
		ConfigManager cfg = config();
		double mx = event.x();
		double my = event.y();
		int cx = this.width / 2;
		int x = cx - 170;
		int w = 340;
		int y = (int) (this.height * 0.18) + 56;
		int rowH = 34;
		int step = rowH + 8;
		if (cfg != null) {
			if (in(mx, my, x, y, w, rowH)) {
				cfg.menuBackground = (cfg.menuBackground + 1) % 3;
				cfg.markDirty();
				return true;
			}
			if (in(mx, my, x, y + step, w, rowH)) {
				cfg.menuAccent = (cfg.menuAccent + 1) % 3;
				cfg.markDirty();
				return true;
			}
			if (in(mx, my, x, y + step * 2, w, rowH)) {
				cfg.menuClock = !cfg.menuClock;
				cfg.markDirty();
				return true;
			}
			if (in(mx, my, x, y + step * 3, w, rowH)) {
				cfg.menuPaperdoll = !cfg.menuPaperdoll;
				cfg.markDirty();
				return true;
			}
			if (in(mx, my, x, y + step * 4, w, rowH)) {
				cfg.menuBob = !cfg.menuBob;
				cfg.markDirty();
				return true;
			}
		}
		int by = y + step * 5 + 18;
		int bw = 180;
		if (in(mx, my, cx - bw / 2, by, bw, 28)) {
			MinecraftClient.getInstance().setScreen(this.parent);
			return true;
		}
		return false;
	}

	private boolean in(double mx, double my, int x, int y, int w, int h) {
		return mx >= x && mx < x + w && my >= y && my < y + h;
	}
}
