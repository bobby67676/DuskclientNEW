package io.duskz.client.gui;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.Click;
import net.minecraft.client.input.CharInput;
import net.minecraft.client.input.KeyInput;
import org.lwjgl.glfw.GLFW;
import net.minecraft.text.Text;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.core.setting.Setting;
import io.duskz.client.core.setting.StringSetting;
import io.duskz.client.module.misc.ClickGuiModule;
import io.duskz.client.util.Mc;

/**
 * DuskZ ClickGUI: five category columns with toggles, expandable settings,
 * sliders, dropdowns, keybind capture and instant search.
 * Opened with Right Shift (configurable Click GUI module bind).
 */
public class ClickGuiScreen extends Screen {
	private static final ModuleCategory[] CATEGORIES = {
		ModuleCategory.COMBAT, ModuleCategory.RENDER, ModuleCategory.PLAYER,
		ModuleCategory.MOVEMENT, ModuleCategory.MISC
	};
	private static final int[] CATEGORY_COLORS = {0xFF8B5CF6, 0xFF06B6D4, 0xFF34D399, 0xFFF59E0B, 0xFFF472B6};
	private static final int[] COLOR_PRESETS = {
		0x8B5CF6, 0x06B6D4, 0xEF4444, 0x22C55E, 0x3B82F6, 0xF59E0B, 0xEC4899, 0xFFFFFF, 0x111111, 0xEAB308
	};

	private static final int HEADER_H = 38;
	private static final int MODULE_H = 19;
	private static final int SETTING_ROW_H = 17;
	private static final int NUMBER_ROW_H = 21;
	private static final int COLOR_SUB_H = 15;
	private static final int FOOTER_H = 18;

	private final long openTime = System.currentTimeMillis();
	private final Map<ModuleCategory, Float> scrollTarget = new HashMap<>();
	private final Map<ModuleCategory, Float> scrollCurrent = new HashMap<>();
	private final Set<Module> expanded = new HashSet<>();
	private final Map<Module, Float> toggleAnim = new HashMap<>();

	private String searchText = "";
	private boolean searchFocused;
	private int lastMouseX;
	private int lastMouseY;

	private Module capturingBind;
	private final boolean[] prevKeys = new boolean[512];
	private StringSetting editingString;
	private StringBuilder editBuffer;

	// Active slider drag state.
	private NumberSetting dragNumber;
	private ColorSetting dragColor;
	private int dragChannel = -1; // 0=R 1=G 2=B for color sliders
	private int sliderX;
	private int sliderW;

	public ClickGuiScreen() {
		super(Text.literal("DuskZ Client"));
		for (ModuleCategory category : CATEGORIES) {
			this.scrollTarget.put(category, 0.0f);
			this.scrollCurrent.put(category, 0.0f);
		}
	}

	// ------------------------------------------------------------ theming

	private boolean darkMode() {
		ClickGuiModule gui = manager() == null ? null : manager().get(ClickGuiModule.class);
		return gui == null || gui.isDarkMode();
	}

	private ModuleManager manager() {
		return ModuleManager.getInstance();
	}

	private int panelColor() {
		return darkMode() ? 0xE60B0B10 : 0xEAF4F5FA;
	}

	private int columnColor() {
		return darkMode() ? 0x8A12121C : 0xFFF0F1F6;
	}

	private int textColor(boolean enabled) {
		if (darkMode()) {
			return enabled ? 0xFFFFFFFF : 0xFF9AA3B2;
		}
		return enabled ? 0xFF14141C : 0xFF6B7280;
	}

	private int subTextColor() {
		return darkMode() ? 0xFF7C8494 : 0xFF9AA3B2;
	}

	// ------------------------------------------------------------ layout

	private int panelX() {
		return 14;
	}

	private int panelY() {
		return 12;
	}

	private int panelW() {
		return Math.max(280, this.width - 28);
	}

	private int panelH() {
		return Math.max(180, this.height - 24);
	}

	private int columnGap() {
		return 8;
	}

	private int columnWidth() {
		int avail = panelW() - 24 - 4 * columnGap();
		return Math.max(118, Math.min(204, avail / 5));
	}

	private int columnsTotalWidth() {
		return 5 * columnWidth() + 4 * columnGap();
	}

	private int columnX(int index) {
		int startX = panelX() + (panelW() - columnsTotalWidth()) / 2;
		return startX + index * (columnWidth() + columnGap());
	}

	private int columnsY() {
		return panelY() + HEADER_H + 6;
	}

	private int columnsBottom() {
		return panelY() + panelH() - FOOTER_H - 6;
	}

	private int categoryColor(ModuleCategory category) {
		for (int i = 0; i < CATEGORIES.length; i++) {
			if (CATEGORIES[i] == category) {
				return CATEGORY_COLORS[i];
			}
		}
		return 0xFF8B5CF6;
	}

	// ------------------------------------------------------------ content

	private List<Module> visibleModules(ModuleCategory category) {
		List<Module> result = new ArrayList<>();
		String needle = this.searchText.trim().toLowerCase(Locale.ROOT);
		for (Module module : manager().getModules(category)) {
			if (needle.isEmpty() || module.getName().toLowerCase(Locale.ROOT).contains(needle)) {
				result.add(module);
			}
		}
		return result;
	}

	private int settingHeight(Setting setting) {
		if (setting instanceof NumberSetting) {
			return NUMBER_ROW_H;
		}
		if (setting instanceof ColorSetting) {
			return SETTING_ROW_H + 3 * COLOR_SUB_H;
		}
		return SETTING_ROW_H;
	}

	private int settingsHeight(Module module) {
		int h = SETTING_ROW_H; // keybind row
		for (Setting setting : module.getSettings()) {
			h += settingHeight(setting);
		}
		return h;
	}

	private int moduleHeight(Module module) {
		return MODULE_H + (this.expanded.contains(module) ? settingsHeight(module) : 0);
	}

	private int contentHeight(ModuleCategory category) {
		int h = 0;
		for (Module module : visibleModules(category)) {
			h += moduleHeight(module) + 3;
		}
		return h;
	}

	// ------------------------------------------------------------ screen lifecycle

	@Override
	protected void init() {
		super.init();
	}

	public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
		// No blur/darkening: the game stays visible behind the panels.
	}

	@Override
	public boolean shouldPause() {
		return false;
	}

	public void handleScroll(double vertical) {
		ClickGuiModule gui = manager() == null ? null : manager().get(ClickGuiModule.class);
		double speed = gui == null ? 1.0 : (double) gui.getScrollSpeed();
		int index = columnAt(this.lastMouseX);
		if (index < 0) {
			return;
		}
		ModuleCategory category = CATEGORIES[index];
		float target = this.scrollTarget.getOrDefault(category, 0.0f);
		target -= (float) (vertical * 22.0 * Math.max(0.2, speed));
		this.scrollTarget.put(category, target);
	}

	private int columnAt(int mouseX) {
		for (int i = 0; i < CATEGORIES.length; i++) {
			int x = columnX(i);
			if (mouseX >= x && mouseX < x + columnWidth()) {
				return i;
			}
		}
		return -1;
	}

	// ------------------------------------------------------------ render

	@Override
	public void render(DrawContext context, int mouseX, int mouseY, float delta) {
		this.lastMouseX = mouseX;
		this.lastMouseY = mouseY;
		float fade = fadeIn();
		int px = panelX();
		int py = panelY();
		int pw = panelW();
		int ph = panelH();

		// Outer panel
		Render2D.roundedRect(context, px, py, pw, ph, 14, Render2D.withAlpha(panelColor(), fade));
		Render2D.roundedBorder(context, px, py, pw, ph, 14, Render2D.withAlpha(darkMode() ? 0xFF2B2B3D : 0xFFD7DAE3, fade));

		drawHeader(context, fade);
		for (int i = 0; i < CATEGORIES.length; i++) {
			drawColumn(context, i, mouseX, mouseY, fade);
		}
		drawFooter(fade);
	}

	private float fadeIn() {
		float f = (System.currentTimeMillis() - this.openTime) / 220.0f;
		f = Math.max(0.0f, Math.min(1.0f, f));
		return 1.0f - (1.0f - f) * (1.0f - f);
	}

	private void drawHeader(DrawContext context, float fade) {
		int px = panelX();
		int py = panelY();
		// Logo
		var matrices = context.getMatrices();
		matrices.pushMatrix();
		matrices.translate((float) px + 16, (float) py + 8);
		matrices.scale(1.6f, 1.6f);
		context.drawText(this.textRenderer, "DuskZ", 0, 0, Render2D.withAlpha(0xFFFFFFFF, fade), false);
		matrices.popMatrix();
		context.drawText(this.textRenderer, "v0.4.0", px + 56, py + 20, Render2D.withAlpha(subTextColor(), fade), false);

		// Search box (centered)
		int sw = 300;
		int sx = panelX() + (panelW() - sw) / 2;
		int sy = py + 8;
		int sh = 22;
		Render2D.roundedRect(context, sx, sy, sw, sh, 7, Render2D.withAlpha(darkMode() ? 0xFF15151F : 0xFFE8EAF1, fade));
		Render2D.roundedBorder(context, sx, sy, sw, sh, 7,
			Render2D.withAlpha(this.searchFocused ? 0xFF8B5CF6 : (darkMode() ? 0xFF2E2E42 : 0xFFC9CFDD), fade));
		String shown = this.searchText.isEmpty() ? "Search modules..." : this.searchText;
		int shownColor = this.searchText.isEmpty() ? subTextColor() : textColor(true);
		context.drawText(this.textRenderer, shown, sx + 10, sy + 7, Render2D.withAlpha(shownColor, fade), false);
		if (this.searchFocused && (System.currentTimeMillis() / 500) % 2 == 0) {
			int tw = this.textRenderer.getWidth(shown);
			context.fill(sx + 10 + tw + 1, sy + 5, sx + 11 + tw + 1, sy + 17, Render2D.withAlpha(0xFFFFFFFF, fade));
		}

		// Enabled count (right)
		int enabled = 0;
		int total = manager().getModules().size();
		for (Module m : manager().getModules()) {
			if (m.isEnabled()) {
				enabled++;
			}
		}
		String count = enabled + " / " + total + " enabled";
		int cw = this.textRenderer.getWidth(count);
		context.drawText(this.textRenderer, count, panelX() + panelW() - 16 - cw, py + 15,
			Render2D.withAlpha(subTextColor(), fade), false);
	}

	private void drawFooter(float fade) {
		int py = panelY() + panelH() - FOOTER_H + 4;
		String hint = this.capturingBind != null
			? "Press a key or mouse button to bind " + this.capturingBind.getName() + "  •  Right-click clears"
			: "Right-click a module to bind  •  Scroll a column to scroll it  •  Right Shift / ESC closes";
		// Footer drawn via the shared context in render(); use last context stored below.
		if (this.lastContext != null) {
			this.lastContext.drawText(this.textRenderer, hint, panelX() + 14, py,
				Render2D.withAlpha(subTextColor(), fade), false);
			String ver = "DuskZ Client v0.4.0";
			int vw = this.textRenderer.getWidth(ver);
			this.lastContext.drawText(this.textRenderer, ver, panelX() + panelW() - 14 - vw, py,
				Render2D.withAlpha(subTextColor(), fade), false);
		}
	}

	private DrawContext lastContext;

	private void drawColumn(DrawContext context, int index, int mouseX, int mouseY, float fade) {
		this.lastContext = context;
		ModuleCategory category = CATEGORIES[index];
		int x = columnX(index);
		int w = columnWidth();
		int y = columnsY();
		int bottom = columnsBottom();
		int color = categoryColor(category);

		// Column background
		Render2D.roundedRect(context, x, y, w, bottom - y, 10, Render2D.withAlpha(columnColor(), fade));

		// Header
		int headerY = y + 8;
		Render2D.roundedRect(context, x + 9, headerY + 1, 8, 8, 4, Render2D.withAlpha(color, fade));
		String name = category.name();
		context.drawText(this.textRenderer, name, x + 22, headerY, Render2D.withAlpha(textColor(true), fade), false);
		List<Module> visible = visibleModules(category);
		String count = String.valueOf(visible.size());
		int cw = this.textRenderer.getWidth(count);
		context.drawText(this.textRenderer, count, x + w - 10 - cw, headerY, Render2D.withAlpha(subTextColor(), fade), false);
		context.fill(x + 9, headerY + 13, x + w - 9, headerY + 14, Render2D.withAlpha(darkMode() ? 0xFF262637 : 0xFFDCE0E9, fade));

		// Scroll state (smooth)
		float target = this.scrollTarget.getOrDefault(category, 0.0f);
		int viewportH = bottom - (headerY + 19);
		int maxScroll = Math.max(0, contentHeight(category) - viewportH);
		target = Math.max(0.0f, Math.min((float) maxScroll, target));
		this.scrollTarget.put(category, target);
		float current = this.scrollCurrent.getOrDefault(category, 0.0f);
		current += (target - current) * 0.22f;
		if (Math.abs(target - current) < 0.05f) {
			current = target;
		}
		this.scrollCurrent.put(category, current);

		// Modules (clipped)
		int listTop = headerY + 19;
		context.enableScissor(x + 2, listTop, x + w - 2, bottom - 4);
		int cy = listTop - (int) current;
		for (Module module : visible) {
			int mh = moduleHeight(module);
			if (cy + mh >= listTop && cy <= bottom) {
				drawModule(context, module, x + 5, cy, w - 10, mouseX, mouseY, fade, color);
			}
			cy += mh + 3;
		}
		context.disableScissor();

		// Scrollbar thumb
		if (maxScroll > 0) {
			int trackH = bottom - listTop - 8;
			float frac = viewportH / (float) Math.max(1, contentHeight(category));
			int thumbH = Math.max(18, (int) (trackH * frac));
			int thumbY = listTop + (int) ((trackH - thumbH) * (current / Math.max(1, maxScroll)));
			Render2D.roundedRect(context, x + w - 7, thumbY, 3, thumbH, 1,
				Render2D.withAlpha(color, fade * 0.75f));
		}
	}

	private void drawModule(DrawContext context, Module module, int x, int y, int w, int mouseX, int mouseY, float fade, int accent) {
		boolean enabled = module.isEnabled();
		boolean expandedModule = this.expanded.contains(module);
		boolean hover = mouseX >= x && mouseX < x + w && mouseY >= y && mouseY < y + MODULE_H;
		int mh = moduleHeight(module);
		int bg = hover ? (darkMode() ? 0xFF1C1C2A : 0xFFFFFFFF) : (darkMode() ? 0xFF15151F : 0xFFF7F8FB);
		Render2D.roundedRect(context, x, y, w, mh, 7, Render2D.withAlpha(bg, fade));
		if (enabled) {
			context.fill(x, y + 4, x + 3, y + Math.min(mh, MODULE_H) - 4, Render2D.withAlpha(accent, fade));
		}

		// Expand chevron
		String chevron = expandedModule ? "v" : ">";
		context.drawText(this.textRenderer, chevron, x + 7, y + 6, Render2D.withAlpha(subTextColor(), fade), false);

		// Name (+ suffix)
		String label = module.getName();
		if (!module.getDisplaySuffix().isEmpty()) {
			label += "  " + module.getDisplaySuffix();
		}
		int nameColor = textColor(enabled);
		if (this.capturingBind == module) {
			nameColor = 0xFFF59E0B;
			label = module.getName() + " ...";
		}
		context.drawText(this.textRenderer, trimToWidth(label, w - 58), x + 16, y + 6,
			Render2D.withAlpha(nameColor, fade), false);

		// Bind chip (when bound)
		if (module.getBind() != -1) {
			String bind = ModuleManager.bindName(module.getBind());
			int bw = this.textRenderer.getWidth(bind);
			context.drawText(this.textRenderer, bind, x + w - 38 - bw, y + 6,
				Render2D.withAlpha(subTextColor(), fade), false);
		}

		// Toggle switch (animated)
		float anim = this.toggleAnim.getOrDefault(module, enabled ? 1.0f : 0.0f);
		anim += ((enabled ? 1.0f : 0.0f) - anim) * 0.3f;
		this.toggleAnim.put(module, anim);
		Render2D.toggleSwitch(context, x + w - 34, y + 3, 28, 14, anim, !darkMode());

		if (expandedModule) {
			int sy = y + MODULE_H + 2;
			sy = drawKeybindRow(context, module, x + 6, sy, w - 12, mouseX, mouseY, fade);
			for (Setting setting : module.getSettings()) {
				sy = drawSetting(context, module, setting, x + 6, sy, w - 12, mouseX, mouseY, fade, accent);
			}
		}
	}

	private int drawKeybindRow(DrawContext context, Module module, int x, int y, int w, int mouseX, int mouseY, float fade) {
		context.drawText(this.textRenderer, "Keybind", x + 4, y + 4, Render2D.withAlpha(subTextColor(), fade), false);
		String bindText = this.capturingBind == module ? "..." : ModuleManager.bindName(module.getBind());
		int bw = Math.max(46, this.textRenderer.getWidth(bindText) + 14);
		int bx = x + w - bw;
		boolean hover = mouseX >= bx && mouseY >= y && mouseX < bx + bw && mouseY < y + 14;
		Render2D.roundedRect(context, bx, y, bw, 13, 4,
			Render2D.withAlpha(hover || this.capturingBind == module ? 0xFF8B5CF6 : (darkMode() ? 0xFF23232F : 0xFFE2E6EF), fade));
		int tw = this.textRenderer.getWidth(bindText);
		context.drawText(this.textRenderer, bindText, bx + (bw - tw) / 2, y + 3,
			Render2D.withAlpha(0xFFFFFFFF, fade), false);
		return y + SETTING_ROW_H;
	}

	private int drawSetting(DrawContext context, Module module, Setting setting, int x, int y, int w, int mouseX, int mouseY, float fade, int accent) {
		if (setting instanceof BooleanSetting bool) {
			context.drawText(this.textRenderer, setting.getName(), x + 4, y + 4,
				Render2D.withAlpha(textColor(true), fade), false);
			float target = bool.getValue() ? 1.0f : 0.0f;
			Render2D.toggleSwitch(context, x + w - 36, y, 30, 15, target, !darkMode());
			return y + SETTING_ROW_H;
		}
		if (setting instanceof NumberSetting number) {
			context.drawText(this.textRenderer, setting.getName(), x + 4, y,
				Render2D.withAlpha(textColor(true), fade), false);
			String value = formatNumber(number.getValue());
			int vw = this.textRenderer.getWidth(value);
			context.drawText(this.textRenderer, value, x + w - 4 - vw, y,
				Render2D.withAlpha(accent, fade), false);
			drawSlider(context, x + 4, y + 11, w - 8, (float) number.getNormalized(), mouseX, mouseY, fade, accent,
				this.dragNumber == number);
			return y + NUMBER_ROW_H;
		}
		if (setting instanceof ModeSetting mode) {
			context.drawText(this.textRenderer, setting.getName(), x + 4, y + 4,
				Render2D.withAlpha(textColor(true), fade), false);
			String value = mode.getValue();
			int vw = this.textRenderer.getWidth(value);
			int vx = x + w - 28 - vw;
			context.drawText(this.textRenderer, "<", vx - 10, y + 4, Render2D.withAlpha(subTextColor(), fade), false);
			context.drawText(this.textRenderer, trimToWidth(value, 90), vx, y + 4,
				Render2D.withAlpha(0xFF06B6D4, fade), false);
			context.drawText(this.textRenderer, ">", vx + vw + 4, y + 4, Render2D.withAlpha(subTextColor(), fade), false);
			return y + SETTING_ROW_H;
		}
		if (setting instanceof StringSetting string) {
			context.drawText(this.textRenderer, setting.getName(), x + 4, y + 4,
				Render2D.withAlpha(textColor(true), fade), false);
			boolean editing = this.editingString == string;
			String value = editing ? this.editBuffer.toString() : string.getValue();
			if (editing && (System.currentTimeMillis() / 500) % 2 == 0) {
				value = value + "|";
			}
			int vw = this.textRenderer.getWidth(value);
			int vx = Math.max(x + 70, x + w - 4 - vw);
			context.drawText(this.textRenderer, trimToWidth(value, w - 76), vx, y + 4,
				Render2D.withAlpha(editing ? 0xFFF59E0B : 0xFF06B6D4, fade), false);
			return y + SETTING_ROW_H;
		}
		if (setting instanceof ColorSetting color) {
			context.drawText(this.textRenderer, setting.getName(), x + 4, y + 4,
				Render2D.withAlpha(textColor(true), fade), false);
			int rgb = color.getRgb();
			Render2D.roundedRect(context, x + w - 34, y + 1, 30, 12, 4, Render2D.withAlpha(0xFF000000 | rgb, fade));
			Render2D.roundedBorder(context, x + w - 34, y + 1, 30, 12, 4, Render2D.withAlpha(0xFF3A3A4D, fade));
			int cy = y + SETTING_ROW_H;
			String[] labels = {"R", "G", "B"};
			for (int channel = 0; channel < 3; channel++) {
				int component = (rgb >> (16 - channel * 8)) & 0xFF;
				context.drawText(this.textRenderer, labels[channel], x + 4, cy + 2,
					Render2D.withAlpha(subTextColor(), fade), false);
				boolean active = this.dragColor == color && this.dragChannel == channel;
				drawSlider(context, x + 16, cy + 4, w - 48, component / 255.0f, mouseX, mouseY, fade,
					0xFF000000 | rgb, active);
				cy += COLOR_SUB_H;
			}
			return cy;
		}
		return y + SETTING_ROW_H;
	}

	private void drawSlider(DrawContext context, int x, int y, int w, float normalized, int mouseX, int mouseY,
			float fade, int accent, boolean active) {
		int trackY = y + 2;
		Render2D.roundedRect(context, x, trackY, w, 4, 2, Render2D.withAlpha(darkMode() ? 0xFF2A2A38 : 0xFFD3D9E4, fade));
		int fillW = (int) (w * Math.max(0.0f, Math.min(1.0f, normalized)));
		if (fillW > 2) {
			Render2D.roundedRect(context, x, trackY, fillW, 4, 2, Render2D.withAlpha(accent, fade));
		}
		int knobX = x + fillW - 3;
		Render2D.roundedRect(context, knobX, trackY - 2, 7, 8, 3,
			Render2D.withAlpha(active ? 0xFFFFFFFF : 0xFFD8DCE6, fade));
	}

	// ------------------------------------------------------------ input

	public boolean mouseClicked(Click click, boolean doubled) {
		if (click == null) {
			return false;
		}
		MinecraftClient client = MinecraftClient.getInstance();
		int button = click.button();
		double mx = client.mouse.getX();
		double my = client.mouse.getY();
		this.lastMouseX = (int) mx;
		this.lastMouseY = (int) my;

		// Bind capture via mouse.
		if (this.capturingBind != null) {
			if (button == 1) {
				this.capturingBind.setBind(-1);
			} else {
				this.capturingBind.setBind(-2 - button);
			}
			finishCapture();
			return true;
		}

		// Search box focus.
		int sw = 300;
		int sx = panelX() + (panelW() - sw) / 2;
		int sy = panelY() + 8;
		if (button == 0 && mx >= sx && mx < sx + sw && my >= sy && my < sy + 22) {
			this.searchFocused = true;
			return true;
		}
		if (button == 0) {
			this.searchFocused = false;
		}
		if (button == 0 && this.editingString != null) {
			finishStringEdit();
		}

		// Column content hit-tests.
		int columnIndex = columnAt((int) mx);
		if (columnIndex >= 0 && my >= columnsY() && my <= columnsBottom()) {
			return handleColumnClick(columnIndex, (int) mx, (int) my, button);
		}

		if (client != null) {
			client.setScreen(null);
		}
		return true;
	}

	private boolean handleColumnClick(int columnIndex, int mx, int my, int button) {
		ModuleCategory category = CATEGORIES[columnIndex];
		int x = columnX(columnIndex) + 5;
		int w = columnWidth() - 10;
		int listTop = columnsY() + 27;
		float scroll = this.scrollCurrent.getOrDefault(category, 0.0f);
		int cy = listTop - (int) scroll;
		for (Module module : visibleModules(category)) {
			int mh = moduleHeight(module);
			if (my >= cy && my < cy + mh && mx >= x && mx < x + w) {
				return handleModuleClick(module, x, cy, w, mx, my, button);
			}
			cy += mh + 3;
		}
		return false;
	}

	private boolean handleModuleClick(Module module, int x, int y, int w, int mx, int my, int button) {
		// Bind capture with right-click on the header row.
		if (button == 1 && my < y + MODULE_H) {
			this.capturingBind = module;
			this.editingString = null;
			return true;
		}
		if (button != 0) {
			return false;
		}
		// Toggle switch.
		if (mx >= x + w - 34 && mx < x + w - 4 && my >= y + 3 && my < y + 17) {
			module.toggle();
			markDirty();
			return true;
		}
		// Header row toggles expansion.
		if (my < y + MODULE_H) {
			if (this.expanded.contains(module)) {
				this.expanded.remove(module);
			} else {
				this.expanded.add(module);
			}
			return true;
		}
		// Settings area.
		int sy = y + MODULE_H + 2;
		// Keybind row.
		if (my >= sy && my < sy + SETTING_ROW_H) {
			this.capturingBind = module;
			return true;
		}
		sy += SETTING_ROW_H;
		for (Setting setting : module.getSettings()) {
			if (handleSettingClick(module, setting, x + 6, sy, w - 12, mx, my, button)) {
				return true;
			}
			sy += settingHeight(setting);
		}
		return false;
	}

	private boolean handleSettingClick(Module module, Setting setting, int x, int y, int w, int mx, int my, int button) {
		if (my < y || my >= y + settingHeight(setting)) {
			return false;
		}
		if (setting instanceof BooleanSetting bool) {
			bool.toggle();
			markDirty();
			ModuleManager.getInstance().playToggleSound(bool.getValue());
			return true;
		}
		if (setting instanceof NumberSetting number) {
			this.sliderX = x + 4;
			this.sliderW = w - 8;
			this.dragNumber = number;
			this.dragColor = null;
			applyNumberDrag(mx);
			return true;
		}
		if (setting instanceof ModeSetting mode) {
			if (mx < x + w / 2) {
				mode.cycle(-1);
			} else {
				mode.cycle(1);
			}
			onSettingChanged(module);
			return true;
		}
		if (setting instanceof StringSetting string) {
			this.editingString = string;
			this.editBuffer = new StringBuilder(string.getValue() == null ? "" : string.getValue());
			this.searchFocused = false;
			return true;
		}
		if (setting instanceof ColorSetting color) {
			int rgbY = y + SETTING_ROW_H;
			if (my < rgbY) {
				// Swatch: cycle presets.
				if (mx >= x + w - 34) {
					int current = color.getRgb();
					int next = COLOR_PRESETS[0];
					for (int i = 0; i < COLOR_PRESETS.length; i++) {
						if (COLOR_PRESETS[i] == current) {
							next = COLOR_PRESETS[(i + 1) % COLOR_PRESETS.length];
							break;
						}
					}
					color.setRgb(next);
					onSettingChanged(module);
				}
				return true;
			}
			int channel = (my - rgbY) / COLOR_SUB_H;
			if (channel >= 0 && channel < 3) {
				this.dragColor = color;
				this.dragChannel = channel;
				this.dragNumber = null;
				this.sliderX = x + 16;
				this.sliderW = w - 48;
				applyColorDrag(mx);
				return true;
			}
			return true;
		}
		return false;
	}

	public boolean mouseDragged(Click click, double dragX, double dragY) {
		if (click == null) {
			return false;
		}
		double mx = MinecraftClient.getInstance().mouse.getX();
		if (this.dragNumber != null) {
			applyNumberDrag((int) mx);
			return true;
		}
		if (this.dragColor != null) {
			applyColorDrag((int) mx);
			return true;
		}
		return false;
	}

	public boolean mouseReleased(Click click) {
		this.dragNumber = null;
		this.dragColor = null;
		this.dragChannel = -1;
		return false;
	}

	private void applyNumberDrag(int mx) {
		if (this.dragNumber == null || this.sliderW <= 0) {
			return;
		}
		float frac = Math.max(0.0f, Math.min(1.0f, (mx - this.sliderX) / (float) this.sliderW));
		this.dragNumber.setNormalized(frac);
		markDirty();
	}

	private void applyColorDrag(int mx) {
		if (this.dragColor == null || this.sliderW <= 0) {
			return;
		}
		float frac = Math.max(0.0f, Math.min(1.0f, (mx - this.sliderX) / (float) this.sliderW));
		int component = Math.round(frac * 255.0f);
		int rgb = this.dragColor.getRgb();
		int shift = 16 - this.dragChannel * 8;
		rgb &= ~(0xFF << shift);
		rgb |= component << shift;
		this.dragColor.setRgb(rgb & 0xFFFFFF);
		markDirty();
	}

	public boolean keyPressed(KeyInput input) {
		// Key handling (bind capture, editing shortcuts, ESC) is polled in tick().
		return true;
	}

	@Override
	public void tick() {
		super.tick();
		long handle = Mc.windowHandle();
		if (handle == 0L) {
			return;
		}
		// Collect rising edges this tick.
		int edgeKey = -1;
		boolean escEdge = false;
		boolean backEdge = false;
		boolean enterEdge = false;
		for (int k = 0; k < 512; k++) {
			boolean down = GLFW.glfwGetKey(handle, k) == GLFW.GLFW_PRESS;
			boolean edge = down && !this.prevKeys[k];
			this.prevKeys[k] = down;
			if (!edge) {
				continue;
			}
			if (edgeKey < 0) {
				edgeKey = k;
			}
			if (k == 256) {
				escEdge = true;
			} else if (k == 259) {
				backEdge = true;
			} else if (k == 257 || k == 335) {
				enterEdge = true;
			}
		}
		if (this.capturingBind != null) {
			if (edgeKey >= 0) {
				if (edgeKey == 256) {
					this.capturingBind.setBind(-1);
				} else {
					this.capturingBind.setBind(edgeKey);
				}
				finishCapture();
			}
			return;
		}
		if (this.editingString != null) {
			if (backEdge && this.editBuffer.length() > 0) {
				this.editBuffer.deleteCharAt(this.editBuffer.length() - 1);
				this.editingString.setValue(this.editBuffer.toString());
				markDirty();
			}
			if (enterEdge) {
				finishStringEdit();
			} else if (escEdge) {
				this.editingString = null;
				this.editBuffer = null;
			}
			return;
		}
		if (this.searchFocused) {
			if (backEdge && !this.searchText.isEmpty()) {
				this.searchText = this.searchText.substring(0, this.searchText.length() - 1);
			}
			if (escEdge) {
				if (!this.searchText.isEmpty()) {
					this.searchText = "";
				} else {
					this.searchFocused = false;
					closeGui();
				}
			} else if (enterEdge) {
				this.searchFocused = false;
			}
			return;
		}
		if (escEdge) {
			closeGui();
		}
	}

	public boolean mouseScrolled(double mouseX, double mouseY, double horizontalAmount, double verticalAmount) {
		this.lastMouseX = (int) mouseX;
		this.lastMouseY = (int) mouseY;
		handleScroll(verticalAmount);
		return true;
	}

	public boolean charTyped(CharInput event) {
		if (event == null) {
			return false;
		}
		String typed = event.asString();
		if (typed == null || typed.length() != 1 || typed.charAt(0) < 32 || typed.charAt(0) == 127) {
			return true;
		}
		if (this.editingString != null && this.editBuffer != null) {
			this.editBuffer.append(typed);
			this.editingString.setValue(this.editBuffer.toString());
			markDirty();
			return true;
		}
		if (this.searchFocused) {
			this.searchText += typed;
			return true;
		}
		return false;
	}

	private void finishCapture() {
		this.capturingBind = null;
		markDirty();
	}

	private void finishStringEdit() {
		if (this.editingString != null && this.editBuffer != null) {
			this.editingString.setValue(this.editBuffer.toString());
			markDirty();
		}
		this.editingString = null;
		this.editBuffer = null;
	}

	private void onSettingChanged(Module module) {
		markDirty();
		if (manager() != null) {
			manager().playToggleSound(true);
		}
	}

	private void markDirty() {
		if (manager() != null && manager().getConfig() != null) {
			manager().getConfig().markDirty();
		}
	}

	private void closeGui() {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client != null) {
			client.setScreen(null);
		}
	}

	// ------------------------------------------------------------ helpers

	private String trimToWidth(String text, int maxWidth) {
		if (text == null || this.textRenderer == null) {
			return text == null ? "" : text;
		}
		if (this.textRenderer.getWidth(text) <= maxWidth) {
			return text;
		}
		while (!text.isEmpty() && this.textRenderer.getWidth(text + "..") > maxWidth) {
			text = text.substring(0, text.length() - 1);
		}
		return text + "..";
	}

	private String formatNumber(double value) {
		if (value == Math.rint(value)) {
			return String.valueOf((long) Math.rint(value));
		}
		String s = String.format(Locale.ROOT, "%.2f", value);
		while (s.contains(".") && s.endsWith("0")) {
			s = s.substring(0, s.length() - 1);
		}
		if (s.endsWith(".")) {
			s = s.substring(0, s.length() - 1);
		}
		return s;
	}
}
