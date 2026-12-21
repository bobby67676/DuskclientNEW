package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.network.PlayerListEntry;
import net.minecraft.client.render.RenderTickCounter;
import java.util.UUID;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** HUD readout: FPS, ping and server/dimension. Ported from Mochi StatsModule. */
public class StatsModule extends Module {
	private final BooleanSetting fps = new BooleanSetting("FPS", true);
	private final BooleanSetting ping = new BooleanSetting("Ping", true);
	private final BooleanSetting server = new BooleanSetting("Server", false);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public StatsModule() {
		super("Stats", "Frame rate, ping and server readout.", ModuleCategory.RENDER);
		addSettings(this.fps, this.ping, this.server, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		StringBuilder sb = new StringBuilder();
		if (this.fps.getValue()) {
			sb.append(client.getCurrentFps()).append(" FPS");
		}
		if (this.ping.getValue()) {
			int ms = -1;
			try {
				if (client.getNetworkHandler() != null) {
					UUID uuid = client.player.getUuid();
					PlayerListEntry entry = client.getNetworkHandler().getPlayerListEntry(uuid);
					if (entry != null) {
						ms = entry.getLatency();
					}
				}
			} catch (RuntimeException ignored) {
			}
			if (sb.length() > 0) {
				sb.append(" | ");
			}
			sb.append(ms >= 0 ? ms + " ms" : "-- ms");
		}
		if (this.server.getValue()) {
			String where = "Singleplayer";
			try {
				if (client.world != null && client.world.getRegistryKey() != null) {
					where = client.world.getRegistryKey().getValue().getPath();
				}
			} catch (RuntimeException ignored) {
			}
			if (sb.length() > 0) {
				sb.append(" | ");
			}
			sb.append(where);
		}
		if (sb.length() == 0) {
			return;
		}
		String text = sb.toString();
		int w = client.textRenderer.getWidth(text) + 16;
		int x = 6, y = 28;
		int alpha = this.bgAlpha.intValue();
		Render2D.roundedRect(context, x, y, w, 18, 5, (alpha << 24) | 0x0B0B10);
		Render2D.roundedRect(context, x + 5, y + 5, 3, 8, 1, 0xFF06B6D4);
		context.drawText(client.textRenderer, text, x + 12, y + 5, 0xFFFFFFFF, false);
	}
}
