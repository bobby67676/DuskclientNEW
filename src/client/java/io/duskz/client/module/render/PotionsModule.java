package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.effect.StatusEffectInstance;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Active potion effects with timers. Ported from Mochi PotionsModule. */
public class PotionsModule extends Module {
	private final BooleanSetting duration = new BooleanSetting("Duration", true);
	private final BooleanSetting amplifier = new BooleanSetting("Amplifier", true);
	private final BooleanSetting durationBar = new BooleanSetting("Duration Bar", true);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public PotionsModule() {
		super("Potions", "Active effects with timers.", ModuleCategory.RENDER);
		addSettings(this.duration, this.amplifier, this.durationBar, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		java.util.List<StatusEffectInstance> effects = new java.util.ArrayList<>();
		for (StatusEffectInstance e : client.player.getStatusEffects()) {
			effects.add(e);
		}
		if (effects.isEmpty()) {
			return;
		}
		int x = client.getWindow().getScaledWidth() - 128;
		int y = 44;
		int alpha = this.bgAlpha.intValue();
		for (StatusEffectInstance e : effects) {
			String name = e.getEffectType().value().getName().getString();
			if (this.amplifier.getValue() && e.getAmplifier() > 0) {
				name += " " + (e.getAmplifier() + 1);
			}
			String durText = "";
			int dur = e.getDuration();
			if (this.duration.getValue()) {
				if (dur < 0 || dur > 1000000) {
					durText = "**:**";
				} else {
					int secs = dur / 20;
					durText = String.format(java.util.Locale.ROOT, "%d:%02d", secs / 60, secs % 60);
				}
			}
			String line = durText.isEmpty() ? name : name + " " + durText;
			int w = client.textRenderer.getWidth(line) + 16;
			Render2D.roundedRect(context, x, y, w, 18, 5, (alpha << 24) | 0x0B0B10);
			int color = 0xFF06B6D4;
			try {
				color = e.getEffectType().value().getColor() | 0xFF000000;
			} catch (RuntimeException ignored) {
			}
			Render2D.roundedRect(context, x + 5, y + 5, 3, 8, 1, color);
			context.drawText(client.textRenderer, line, x + 12, y + 5, 0xFFFFFFFF, false);
			if (this.durationBar.getValue() && dur > 0 && dur < 100000) {
				float frac = Math.min(1.0f, dur / (20.0f * 60.0f * 5.0f));
				context.fill(x + 3, y + 22, x + 3 + (int) ((w - 6) * frac), y + 24, color);
			}
			y += 22;
		}
	}
}
