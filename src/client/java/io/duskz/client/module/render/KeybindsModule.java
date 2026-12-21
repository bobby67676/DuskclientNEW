package io.duskz.client.module.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/**
 * Bound-module HUD list. Ported from Mochi KeyBindsModule and the reference
 * GUI's Keybinds settings (Mode / Alignment / Bind Mode).
 */
public class KeybindsModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Individual", "Individual", "All");
	private final ModeSetting alignment = new ModeSetting("Alignment", "Left", "Left", "Right");
	private final BooleanSetting onlyEnabled = new BooleanSetting("Only Enabled", false);
	private final BooleanSetting showBinds = new BooleanSetting("Bind Mode", true);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public KeybindsModule() {
		super("Keybinds", "Shows bound modules and their state.", ModuleCategory.RENDER);
		addSettings(this.mode, this.alignment, this.onlyEnabled, this.showBinds, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		List<Module> shown = new ArrayList<>();
		for (Module m : ModuleManager.getInstance().getModules()) {
			if (m.getBind() == -1) {
				continue;
			}
			if (this.onlyEnabled.getValue() && !m.isEnabled() && !m.isActivation()) {
				continue;
			}
			shown.add(m);
		}
		if (shown.isEmpty()) {
			return;
		}
		int maxW = 0;
		List<String[]> rows = new ArrayList<>();
		for (Module m : shown) {
			String state = m.isActivation() ? "Press" : (m.isEnabled() ? "ON" : "OFF");
			String left = m.getName();
			String right = this.showBinds.getValue() ? ModuleManager.bindName(m.getBind()) : state;
			if (this.mode.is("All")) {
				right = state;
			}
			int w = client.textRenderer.getWidth(left) + 10 + client.textRenderer.getWidth(right);
			maxW = Math.max(maxW, w);
			rows.add(new String[] {left, right, state});
		}
		int panelW = maxW + 16;
		int screenW = client.getWindow().getScaledWidth();
		int x = this.alignment.is("Right") ? screenW - panelW - 6 : 6;
		int y = 84;
		int h = rows.size() * 14 + 8;
		int alpha = this.bgAlpha.intValue();
		Render2D.roundedRect(context, x, y, panelW, h, 5, (alpha << 24) | 0x0B0B10);
		int rowY = y + 4;
		for (String[] row : rows) {
			context.drawText(client.textRenderer, row[0], x + 8, rowY, 0xFFFFFFFF, false);
			int rw = client.textRenderer.getWidth(row[1]);
			int color = row[2].equals("ON") ? 0xFF4ADE80 : row[2].equals("Press") ? 0xFF06B6D4 : 0xFF9A9AA8;
			context.drawText(client.textRenderer, row[1], x + panelW - 8 - rw, rowY, color, false);
			rowY += 14;
		}
	}
}
