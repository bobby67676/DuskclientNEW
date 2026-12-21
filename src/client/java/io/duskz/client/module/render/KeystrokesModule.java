package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Movement keys and mouse buttons as they are pressed. Ported from Mochi KeystrokesModule. */
public class KeystrokesModule extends Module {
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public KeystrokesModule() {
		super("Keystrokes", "Movement keys and mouse buttons as they are pressed.", ModuleCategory.RENDER);
		addSettings(this.bgAlpha);
	}

	private void key(DrawContext context, MinecraftClient client, int x, int y, int w, int h, String label, boolean pressed) {
		int panel = pressed ? 0xFF8B5CF6 : ((this.bgAlpha.intValue() << 24) | 0x0B0B10);
		Render2D.roundedRect(context, x, y, w, h, 4, panel);
		int tw = client.textRenderer.getWidth(label);
		context.drawText(client.textRenderer, label, x + (w - tw) / 2, y + (h - 8) / 2 + 1, 0xFFFFFFFF, false);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.options == null) {
			return;
		}
		int x = 8;
		int y = client.getWindow().getScaledHeight() - 92;
		int cell = 24;
		key(context, client, x + cell + 2, y, cell, cell, "W", client.options.forwardKey.isPressed());
		key(context, client, x, y + cell + 2, cell, cell, "A", client.options.leftKey.isPressed());
		key(context, client, x + cell + 2, y + cell + 2, cell, cell, "S", client.options.backKey.isPressed());
		key(context, client, x + (cell + 2) * 2, y + cell + 2, cell, cell, "D", client.options.rightKey.isPressed());
		// Mouse buttons row
		int my = y + (cell + 2) * 2 + 2;
		boolean attack = client.options.attackKey.isPressed();
		key(context, client, x, my, cell + 12, 16, "LMB", attack);
		key(context, client, x + cell + 14, my, cell + 12, 16, "RMB", client.options.useKey.isPressed());
	}
}
