package io.duskz.client.core;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import io.duskz.client.gui.Render2D;
import io.duskz.client.module.misc.ClickGuiModule;
import io.duskz.client.module.misc.NotificationsModule;
import io.duskz.client.util.Mc;

/** Toast notifications shown bottom-right, fed by module toggles and module alerts. */
public final class Notifications {
	private static final class Entry {
		final String title;
		final String sub;
		final long bornMs;
		final long durationMs;

		Entry(String title, String sub, long durationMs) {
			this.title = title;
			this.sub = sub;
			this.bornMs = System.currentTimeMillis();
			this.durationMs = durationMs;
		}
	}

	private static final List<Entry> ENTRIES = new ArrayList<>();

	private Notifications() {
	}

	public static void push(String title, String sub) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		NotificationsModule module = manager.get(NotificationsModule.class);
		if (module != null && !manager.isLoading() && !module.isEnabled()) {
			return;
		}
		long duration = 2600L;
		if (module != null) {
			duration = (long) (module.getDurationSetting().getValue() * 1000.0);
		}
		ENTRIES.add(new Entry(title, sub, duration));
		while (ENTRIES.size() > 6) {
			ENTRIES.remove(0);
		}
	}

	public static void render(DrawContext context) {
		MinecraftClient client = Mc.mc();
		if (client == null || ENTRIES.isEmpty()) {
			ENTRIES.removeIf(e -> System.currentTimeMillis() - e.bornMs > e.durationMs + 400);
			return;
		}
		long now = System.currentTimeMillis();
		ENTRIES.removeIf(e -> now - e.bornMs > e.durationMs + 400);

		ClickGuiModule gui = ModuleManager.getInstance() != null ? ModuleManager.getInstance().get(ClickGuiModule.class) : null;
		boolean dark = gui == null || gui.isDarkMode();
		int panel = dark ? 0xE60B0B10 : 0xE6F2F2F5;
		int text = dark ? 0xFFFFFFFF : 0xFF111118;
		int subText = dark ? 0xFF9A9AA8 : 0xFF5A5A68;

		TextRenderer font = client.textRenderer;
		int width = client.getWindow().getScaledWidth();
		int height = client.getWindow().getScaledHeight();
		int y = height - 78;
		for (int i = ENTRIES.size() - 1; i >= 0; i--) {
			Entry e = ENTRIES.get(i);
			long age = now - e.bornMs;
			float fadeIn = Math.min(1.0f, age / 180.0f);
			float fadeOut = Math.min(1.0f, Math.max(0.0f, (e.durationMs + 400 - age) / 400.0f));
			float alpha = Math.min(fadeIn, fadeOut);
			if (alpha <= 0.01f) {
				continue;
			}
			int titleW = font.getWidth(e.title);
			int subW = e.sub == null || e.sub.isEmpty() ? 0 : font.getWidth(e.sub);
			int w = Math.max(titleW, subW) + 26;
			int h = e.sub == null || e.sub.isEmpty() ? 22 : 32;
			int x = width - w - 10;
			float slide = (1.0f - fadeIn) * 24.0f;
			int xi = (int) (x + slide);
			int a = (int) (alpha * 255) << 24;
			Render2D.roundedRect(context, xi, y - h, w, h, 6, (panel & 0x00FFFFFF) | a);
			// purple/cyan accent bar
			int accent = alpha < 0.99f ? (0xFF8B5CF6 & 0x00FFFFFF) | a : 0xFF8B5CF6;
			Render2D.roundedRect(context, xi + 4, y - h + 5, 3, h - 10, 1, accent);
			context.drawText(font, e.title, xi + 12, y - h + 6, (text & 0x00FFFFFF) | a, false);
			if (e.sub != null && !e.sub.isEmpty()) {
				context.drawText(font, e.sub, xi + 12, y - h + 18, (subText & 0x00FFFFFF) | a, false);
			}
			y -= h + 6;
		}
	}
}
