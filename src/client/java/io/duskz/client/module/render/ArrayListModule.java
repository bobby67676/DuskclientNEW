package io.duskz.client.module.render;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Displays enabled modules (top-right, sorted by name width). Ported from Mochi ArrayListModule. */
public class ArrayListModule extends Module {
	private final BooleanSetting background = new BooleanSetting("Background", true);
	private final BooleanSetting accentBar = new BooleanSetting("Accent Bar", true);
	private final BooleanSetting showValue = new BooleanSetting("Show Value", true);
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x8B5CF6);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 163.0, 5.0);
	private final Map<String, Long> shownSince = new HashMap<>();

	public ArrayListModule() {
		super("Array List", "Displays enabled modules.", ModuleCategory.RENDER);
		addSettings(this.background, this.accentBar, this.showValue, this.customColor, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		long now = System.currentTimeMillis();
		List<Module> enabled = new ArrayList<>();
		for (Module m : io.duskz.client.core.ModuleManager.getInstance().getModules()) {
			if (m.isEnabled() && !(m instanceof io.duskz.client.module.misc.ClickGuiModule)) {
				enabled.add(m);
			}
		}
		// Track fade-in times and drop stale entries.
		shownSince.keySet().retainAll(enabled.stream().map(Module::getName).collect(java.util.stream.Collectors.toSet()));
		for (Module m : enabled) {
			shownSince.putIfAbsent(m.getName(), now);
		}

		record Row(String text, int width) {
		}
		List<Row> rows = new ArrayList<>();
		for (Module m : enabled) {
			String text = m.getName();
			if (this.showValue.getValue() && !m.getDisplaySuffix().isEmpty()) {
				text += " " + m.getDisplaySuffix();
			}
			rows.add(new Row(text, client.textRenderer.getWidth(text)));
		}
		rows.sort((a, b) -> Integer.compare(b.width(), a.width()));

		int screenW = client.getWindow().getScaledWidth();
		int y = 6;
		int rowH = 15;
		for (Row row : rows) {
			long born = shownSince.getOrDefault(row.text(), now);
			float in = Math.min(1.0f, (now - born) / 220.0f);
			int w = row.width() + 16;
			int x = screenW - w - 6;
			if (this.background.getValue()) {
				int col = Render2D.withAlpha(0xFF0B0B10, (this.bgAlpha.intValue() / 255.0f) * in);
				Render2D.roundedRect(context, x, y, w, rowH, 4, col);
			}
			if (this.accentBar.getValue()) {
				int accent = Render2D.withAlpha(this.customColor.getColor(), in);
				Render2D.roundedRect(context, x + w - 5, y + 3, 2, rowH - 6, 1, accent);
			}
			int textColor = Render2D.withAlpha(0xFFFFFFFF, in);
			context.drawText(client.textRenderer, row.text(), x + 6, y + 4, textColor, false);
			y += rowH + 2;
		}
	}
}
