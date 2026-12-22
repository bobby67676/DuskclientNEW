package com.duskz.gui;

import com.duskz.DuskZClient;
import com.duskz.config.Config;
import com.duskz.module.Module;
import com.duskz.module.ModuleManager;
import com.duskz.util.Draw;

import java.util.List;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;

/** The DuskZ click GUI: a dark purple panel listing every module. */
public class ClickGuiScreen extends Screen {
	private static final int COLUMNS = 2;
	private static final int ROW_HEIGHT = 20;
	private static final int HEADER_HEIGHT = 32;
	private static final int FOOTER_HEIGHT = 24;
	private static ClickGuiScreen instance;

	private int panelX;
	private int panelY;
	private int panelWidth;
	private int panelHeight;
	private int scroll;

	private ClickGuiScreen() {
		super(Component.literal("DuskZ Client"));
	}

	public static ClickGuiScreen getInstance() {
		if (instance == null) {
			instance = new ClickGuiScreen();
		}

		return instance;
	}

	@Override
	protected void init() {
		List<Module> modules = ModuleManager.getModules();
		int rows = (modules.size() + COLUMNS - 1) / COLUMNS;
		int visibleRows = Math.max(4, rows);
		this.panelWidth = Math.min(420, Math.max(260, this.width - 40));
		this.panelHeight = HEADER_HEIGHT + visibleRows * ROW_HEIGHT + FOOTER_HEIGHT;
		this.panelX = (this.width - this.panelWidth) / 2;
		this.panelY = (this.height - this.panelHeight) / 2;
		this.scroll = Mth.clamp(this.scroll, 0, this.maxScroll());
	}

	private int columnWidth() {
		return (this.panelWidth - 24) / COLUMNS;
	}

	private int rowWidth() {
		return this.columnWidth() - 6;
	}

	private int rowX(int index) {
		return this.panelX + 12 + (index % COLUMNS) * this.columnWidth();
	}

	private int rowY(int index) {
		return this.panelY + HEADER_HEIGHT + 8 + (index / COLUMNS) * ROW_HEIGHT - this.scroll;
	}

	private int maxScroll() {
		int rows = (ModuleManager.getModules().size() + COLUMNS - 1) / COLUMNS;
		int contentHeight = rows * ROW_HEIGHT;
		int available = this.panelHeight - HEADER_HEIGHT - FOOTER_HEIGHT - 8;
		return Math.max(0, contentHeight - available);
	}

	private int rowAt(double mouseX, double mouseY) {
		List<Module> modules = ModuleManager.getModules();

		for (int index = 0; index < modules.size(); index++) {
			int x = this.rowX(index);
			int y = this.rowY(index);

			if (mouseX >= x && mouseX < x + this.rowWidth() && mouseY >= y && mouseY < y + ROW_HEIGHT - 4) {
				return index;
			}
		}

		return -1;
	}

	@Override
	public void render(GuiGraphics graphics, int mouseX, int mouseY, float delta) {
		graphics.fill(0, 0, this.width, this.height, 0xB304020C);

		graphics.fill(this.panelX - 1, this.panelY - 1, this.panelX + this.panelWidth + 1, this.panelY + this.panelHeight + 1, Draw.ACCENT);
		graphics.fill(this.panelX, this.panelY, this.panelX + this.panelWidth, this.panelY + this.panelHeight, Draw.PANEL_SOLID);
		graphics.fill(this.panelX, this.panelY, this.panelX + this.panelWidth, this.panelY + HEADER_HEIGHT - 2, Draw.PANEL_HEADER);
		graphics.fill(this.panelX, this.panelY + HEADER_HEIGHT - 2, this.panelX + this.panelWidth, this.panelY + HEADER_HEIGHT - 1, Draw.ACCENT);

		Draw.text(graphics, this.font, "DUSKZ", this.panelX + 12, this.panelY + 10, Draw.ACCENT);
		Draw.text(graphics, this.font, "client", this.panelX + 14 + this.font.width("DUSKZ"), this.panelY + 10, Draw.TEXT_DIM);
		Draw.textRight(graphics, this.font, "v" + DuskZClient.VERSION + "  -  ESC to close", this.panelX + this.panelWidth - 12, this.panelY + 10, Draw.TEXT_DIM);

		int hoveredIndex = this.rowAt(mouseX, mouseY);
		List<Module> modules = ModuleManager.getModules();

		for (int index = 0; index < modules.size(); index++) {
			Module module = modules.get(index);
			int x = this.rowX(index);
			int y = this.rowY(index);
			int width = this.rowWidth();
			int height = ROW_HEIGHT - 4;

			if (y < this.panelY + HEADER_HEIGHT || y + height > this.panelY + this.panelHeight - FOOTER_HEIGHT) {
				continue;
			}

			graphics.fill(x, y, x + width, y + height, module.isEnabled() ? Draw.PANEL_ROW_ON : Draw.PANEL_ROW);

			if (index == hoveredIndex) {
				graphics.fill(x, y, x + width, y + height, 0x33A855F7);
			}

			if (module.isEnabled()) {
				graphics.fill(x, y, x + 2, y + height, Draw.ACCENT);
			}

			Draw.text(graphics, this.font, module.getName(), x + 8, y + 4, module.isEnabled() ? Draw.TEXT : Draw.TEXT_DIM);

			String state = module.isEnabled() ? "ON" : "OFF";
			Draw.textRight(graphics, this.font, state, x + width - 8, y + 4, module.isEnabled() ? Draw.ON : Draw.OFF);
		}

		graphics.fill(this.panelX, this.panelY + this.panelHeight - FOOTER_HEIGHT, this.panelX + this.panelWidth, this.panelY + this.panelHeight, Draw.PANEL_HEADER);
		graphics.fill(this.panelX, this.panelY + this.panelHeight - FOOTER_HEIGHT, this.panelX + this.panelWidth, this.panelY + this.panelHeight - FOOTER_HEIGHT + 1, 0x55A855F7);

		String footer = hoveredIndex >= 0
				? modules.get(hoveredIndex).getDescription()
				: "Click a module to toggle it";

		Draw.text(graphics, this.font, footer, this.panelX + 12, this.panelY + this.panelHeight - FOOTER_HEIGHT + 8, hoveredIndex >= 0 ? Draw.ACCENT_SOFT : Draw.TEXT_DIM);
	}

	@Override
	public boolean mouseClicked(MouseButtonEvent event, boolean doubleClick) {
		if (event.button() == 0) {
			int index = this.rowAt(event.x(), event.y());

			if (index >= 0) {
				ModuleManager.getModules().get(index).toggle();
				Config.save();
				return true;
			}
		}

		return super.mouseClicked(event, doubleClick);
	}

	@Override
	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
		int maxScroll = this.maxScroll();

		if (maxScroll > 0) {
			this.scroll = Mth.clamp(this.scroll - (int) (verticalAmount * 12.0D), 0, maxScroll);
			return true;
		}

		return super.mouseScrolled(mouseX, mouseY, horizontalAmount, verticalAmount);
	}
}
