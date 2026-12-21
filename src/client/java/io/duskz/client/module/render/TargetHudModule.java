package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Information about the current combat target. Ported from Mochi TargetHUDModule. */
public class TargetHudModule extends Module {
	private final ColorSetting customColor = new ColorSetting("Custom Color", 0x8B5CF6);
	private final NumberSetting scale = new NumberSetting("Scale", 0.8, 1.6, 1.0, 0.05);
	private final NumberSetting transparency = new NumberSetting("Transparency", 0.0, 255.0, 158.0, 5.0);

	public TargetHudModule() {
		super("Target HUD", "Displays information about the current combat target.", ModuleCategory.RENDER);
		addSettings(this.customColor, this.scale, this.transparency);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		Entity target = io.duskz.client.module.combat.AimAssistModule.getLastTarget();
		if (target == null || !target.isAlive() || target.isRemoved()) {
			Entity cross = Mc.crosshairEntity();
			target = cross;
		}
		if (!(target instanceof LivingEntity living) || target == client.player) {
			return;
		}
		float dist = client.player.distanceTo(target);
		if (dist > 32.0f) {
			return;
		}
		String name = target instanceof PlayerEntity p ? p.getGameProfile().getName() : target.getName().getString();
		int w = 104;
		int h = 40;
		int x = client.getWindow().getScaledWidth() - w - 12;
		int y = client.getWindow().getScaledHeight() - 110;
		int alpha = this.transparency.intValue();
		Render2D.roundedRect(context, x, y, w, h, 7, (alpha << 24) | 0x0B0B10);
		Render2D.roundedRect(context, x + 5, y + 5, 3, h - 10, 1, this.customColor.getColor());
		context.drawText(client.textRenderer, name, x + 12, y + 6, 0xFFFFFFFF, false);
		float frac = living.getMaxHealth() > 0 ? Math.max(0.0f, Math.min(1.0f, living.getHealth() / living.getMaxHealth())) : 0.0f;
		int barX = x + 12;
		int barW = w - 20;
		Render2D.roundedRect(context, barX, y + 19, barW, 5, 2, 0xFF26262E);
		Render2D.roundedRect(context, barX, y + 19, (int) (barW * frac), 5, 2, this.customColor.getColor());
		String info = String.format(java.util.Locale.ROOT, "%.1f HP | %.1fm", living.getHealth(), dist);
		context.drawText(client.textRenderer, info, x + 12, y + 29, 0xFFB9B9C9, false);
	}
}
