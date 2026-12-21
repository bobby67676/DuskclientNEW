package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.EquipmentSlot;
import net.minecraft.item.ItemStack;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.util.Mc;

/** Worn armour and offhand with durability. Ported from Mochi ArmorModule. */
public class ArmorModule extends Module {
	private final BooleanSetting durability = new BooleanSetting("Durability", true);
	private final BooleanSetting percentage = new BooleanSetting("Percentage", true);
	private final BooleanSetting offhand = new BooleanSetting("Offhand", true);
	private final NumberSetting bgAlpha = new NumberSetting("BG Alpha", 0.0, 255.0, 150.0, 5.0);

	public ArmorModule() {
		super("Armor", "Worn armour and offhand with durability.", ModuleCategory.RENDER);
		addSettings(this.durability, this.percentage, this.offhand, this.bgAlpha);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null) {
			return;
		}
		EquipmentSlot[] slots = {EquipmentSlot.HEAD, EquipmentSlot.CHEST, EquipmentSlot.LEGS, EquipmentSlot.FEET};
		java.util.List<ItemStack> stacks = new java.util.ArrayList<>();
		for (EquipmentSlot slot : slots) {
			stacks.add(client.player.getEquippedStack(slot));
		}
		if (this.offhand.getValue()) {
			stacks.add(client.player.getOffHandStack());
		}
		boolean any = false;
		for (ItemStack s : stacks) {
			if (s != null && !s.isEmpty()) {
				any = true;
				break;
			}
		}
		if (!any) {
			return;
		}
		int itemW = 34;
		int w = itemW * stacks.size() + 8;
		int x = client.getWindow().getScaledWidth() - w - 8;
		int y = 8;
		int alpha = this.bgAlpha.intValue();
		Render2D.roundedRect(context, x, y, w, 34, 6, (alpha << 24) | 0x0B0B10);
		int cx = x + 5;
		for (ItemStack s : stacks) {
			if (s == null || s.isEmpty()) {
				cx += itemW;
				continue;
			}
			context.drawItem(s, cx + 4, y + 3);
			if (this.durability.getValue() && s.isDamageable()) {
				int max = s.getMaxDamage();
				int remain = max - s.getDamage();
				String text = this.percentage.getValue() && max > 0
					? Math.round(remain * 100.0f / max) + "%"
					: Integer.toString(remain);
				int tw = client.textRenderer.getWidth(text);
				context.drawText(client.textRenderer, text, cx + (itemW - tw) / 2, y + 21, 0xFFFFFFFF, true);
				if (max > 0) {
					float frac = Math.max(0.0f, Math.min(1.0f, remain / (float) max));
					int barColor = frac > 0.5f ? 0xFF4ADE80 : frac > 0.25f ? 0xFFFACC15 : 0xFFF87171;
					context.fill(cx + 3, y + 30, cx + 3 + (int) ((itemW - 6) * frac), y + 32, barColor);
				}
			}
			cx += itemW;
		}
	}
}
