package io.duskz.client.module.render;

import java.util.HashMap;
import java.util.Map;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Animated top-center pill announcing module toggles. Ported from Mochi DynamicIslandModule. */
public class DynamicIslandModule extends Module {
	private final Map<String, Boolean> lastStates = new HashMap<>();
	private String currentText = "";
	private long currentSince = 0L;

	public DynamicIslandModule() {
		super("Dynamic Island", "Displays an animated media and game HUD.", ModuleCategory.RENDER);
	}

	@Override
	public void onTick() {
		if (io.duskz.client.core.ModuleManager.getInstance() == null) {
			return;
		}
		for (Module m : io.duskz.client.core.ModuleManager.getInstance().getModules()) {
			Boolean prev = this.lastStates.put(m.getName(), m.isEnabled());
			if (prev != null && prev != m.isEnabled()) {
				this.currentText = m.getName() + (m.isEnabled() ? "  ON" : "  OFF");
				this.currentSince = System.currentTimeMillis();
			}
		}
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || this.currentText.isEmpty()) {
			return;
		}
		long age = System.currentTimeMillis() - this.currentSince;
		if (age > 2200) {
			this.currentText = "";
			return;
		}
		float in = Math.min(1.0f, age / 200.0f);
		float out = Math.min(1.0f, Math.max(0.0f, (2200 - age) / 350.0f));
		float a = Math.min(in, out);
		int w = client.textRenderer.getWidth(this.currentText) + 34;
		int h = 22;
		int x = (client.getWindow().getScaledWidth() - w) / 2;
		int y = 8;
		Render2D.roundedRect(context, x, y, w, h, 11, Render2D.withAlpha(0xE60B0B10, a));
		int dotColor = this.currentText.endsWith("ON") ? 0xFF4ADE80 : 0xFFF87171;
		Render2D.roundedRect(context, x + 10, y + 8, 6, 6, 3, Render2D.withAlpha(dotColor, a));
		context.drawText(client.textRenderer, this.currentText, x + 22, y + 7, Render2D.withAlpha(0xFFFFFFFF, a), false);
	}
}
