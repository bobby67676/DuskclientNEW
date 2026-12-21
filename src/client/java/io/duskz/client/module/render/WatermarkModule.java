package io.duskz.client.module.render;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Client watermark (top-left): DuskZ name, username and optional clock. */
public class WatermarkModule extends Module {
	private final BooleanSetting username = new BooleanSetting("Username", true);
	private final BooleanSetting clock = new BooleanSetting("Clock", false);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public WatermarkModule() {
		super("Watermark", "Client mark with name, user and clock.", ModuleCategory.RENDER);
		addSettings(this.username, this.clock, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		StringBuilder sb = new StringBuilder("DuskZ v0.4.0");
		if (this.username.getValue()) {
			try {
				sb.append(" | ").append(client.getSession().getUsername());
			} catch (RuntimeException ignored) {
			}
		}
		if (this.clock.getValue()) {
			sb.append(" | ").append(LocalTime.now().format(DateTimeFormatter.ofPattern("HH:mm")));
		}
		String text = sb.toString();
		int w = client.textRenderer.getWidth(text) + 16;
		int x = 6, y = 6;
		int alpha = this.bgAlpha.intValue();
		Render2D.roundedRect(context, x, y, w, 18, 5, (alpha << 24) | 0x0B0B10);
		Render2D.roundedRect(context, x + 5, y + 5, 3, 8, 1, 0xFF8B5CF6);
		context.drawText(client.textRenderer, text, x + 12, y + 5, 0xFFFFFFFF, false);
	}
}
