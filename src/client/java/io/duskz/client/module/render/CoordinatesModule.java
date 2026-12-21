package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Position, facing and dimension readout. Ported from Mochi CoordinatesModule. */
public class CoordinatesModule extends Module {
	private final BooleanSetting netherCoords = new BooleanSetting("Nether Coords", true);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public CoordinatesModule() {
		super("Coordinates", "Your position, facing, dimension and biome.", ModuleCategory.RENDER);
		addSettings(this.netherCoords, this.bgAlpha);
	}

	private static String direction(float yaw) {
		float wrapped = ((yaw % 360.0f) + 360.0f) % 360.0f;
		String[] dirs = {"South", "Southwest", "West", "Northwest", "North", "Northeast", "East", "Southeast"};
		return dirs[(int) Math.floor(wrapped / 45.0 + 0.5) % 8];
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		double x = client.player.getX();
		double y = client.player.getY();
		double z = client.player.getZ();
		String line1 = String.format(java.util.Locale.ROOT, "XYZ: %.1f / %.1f / %.1f", x, y, z);
		String line2 = direction(client.player.getYaw());
		try {
			if (client.world != null && client.world.getRegistryKey() != null) {
				String dim = client.world.getRegistryKey().getValue().getPath();
				line2 = line2 + " | " + dim;
				if (this.netherCoords.getValue()) {
					boolean isNether = dim.contains("nether");
					boolean isOverworld = dim.contains("overworld");
					if (isNether) {
						line2 += String.format(java.util.Locale.ROOT, " | OW: %.0f / %.0f", x * 8, z * 8);
					} else if (isOverworld) {
						line2 += String.format(java.util.Locale.ROOT, " | Nether: %.0f / %.0f", x / 8, z / 8);
					}
				}
			}
		} catch (RuntimeException ignored) {
		}
		int w = Math.max(client.textRenderer.getWidth(line1), client.textRenderer.getWidth(line2)) + 16;
		int x0 = 6, y0 = 50;
		int alpha = this.bgAlpha.intValue();
		Render2D.roundedRect(context, x0, y0, w, 30, 5, (alpha << 24) | 0x0B0B10);
		Render2D.roundedRect(context, x0 + 5, y0 + 6, 3, 18, 1, 0xFF8B5CF6);
		context.drawText(client.textRenderer, line1, x0 + 12, y0 + 5, 0xFFFFFFFF, false);
		context.drawText(client.textRenderer, line2, x0 + 12, y0 + 17, 0xFFB9B9C9, false);
	}
}
