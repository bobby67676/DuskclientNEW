package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Projected name/health/durability tags above players. Ported from Mochi NameTagsModule. */
public class NametagsModule extends Module {
	private final BooleanSetting health = new BooleanSetting("Health", true);
	private final BooleanSetting armor = new BooleanSetting("Armor", true);
	private final BooleanSetting heldItem = new BooleanSetting("Held Item", false);
	private final NumberSetting range = new NumberSetting("Range", 8.0, 64.0, 32.0, 2.0);

	public NametagsModule() {
		super("Nametags", "Shows player names, health and armor above their heads.", ModuleCategory.RENDER);
		addSettings(this.health, this.armor, this.heldItem, this.range);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
		for (Entity e : client.world.getEntities()) {
			if (!(e instanceof LivingEntity living) || e == client.player) {
				continue;
			}
			boolean isPlayer = e instanceof PlayerEntity;
			if (!isPlayer) {
				continue;
			}
			double dist = client.player.distanceTo(e);
			if (dist > this.range.getValue()) {
				continue;
			}
			Proj.Projected p = Proj.project(e.getEyePos().add(0, 0.45, 0));
			if (p == null) {
				continue;
			}
			boolean friend = friends != null && io.duskz.client.core.ModuleManager.getInstance().isFriend(e);
			String name = isPlayer ? ((PlayerEntity) e).getGameProfile().getName() : e.getName().getString();
			String topLine = name;
			String bottomLine = "";
			if (this.health.getValue()) {
				bottomLine = String.format(java.util.Locale.ROOT, "%.0f HP", living.getHealth());
			}
			int nameColor = friend ? 0xFF55FF55 : 0xFFFFFFFF;
			int w = client.textRenderer.getWidth(topLine);
			int x = (int) p.x - w / 2;
			int y = (int) p.y - 14;
			Render2D.roundedRect(context, x - 4, y - 2, w + 8, bottomLine.isEmpty() ? 13 : 23, 3, 0x990B0B10);
			context.drawText(client.textRenderer, topLine, x, y, nameColor, false);
			if (!bottomLine.isEmpty()) {
				int bw = client.textRenderer.getWidth(bottomLine);
				context.drawText(client.textRenderer, bottomLine, (int) p.x - bw / 2, y + 10, 0xFFFF8888, false);
			}
			if (this.armor.getValue() && e instanceof PlayerEntity pe) {
				drawArmorRow(context, pe, (int) p.x, y - 20);
			}
			if (this.heldItem.getValue()) {
				ItemStack held = living.getMainHandStack();
				if (!held.isEmpty()) {
					String heldName = held.getName().getString();
					int hw = client.textRenderer.getWidth(heldName);
					context.drawText(client.textRenderer, heldName, (int) p.x - hw / 2, y + (bottomLine.isEmpty() ? 12 : 22), 0xFF06B6D4, true);
				}
			}
		}
	}

	private void drawArmorRow(DrawContext context, PlayerEntity player, int centerX, int y) {
		ItemStack[] armor = {
			player.getEquippedStack(net.minecraft.entity.EquipmentSlot.FEET),
			player.getEquippedStack(net.minecraft.entity.EquipmentSlot.LEGS),
			player.getEquippedStack(net.minecraft.entity.EquipmentSlot.CHEST),
			player.getEquippedStack(net.minecraft.entity.EquipmentSlot.HEAD)
		};
		int totalW = 0;
		for (ItemStack s : armor) {
			if (s != null && !s.isEmpty()) {
				totalW += 18;
			}
		}
		if (totalW == 0) {
			return;
		}
		int x = centerX - totalW / 2;
		for (ItemStack s : armor) {
			if (s == null || s.isEmpty()) {
				continue;
			}
			Render2D.roundedRect(context, x - 1, y - 1, 18, 18, 3, 0x800B0B10);
			context.drawItem(s, x, y);
			x += 18;
		}
	}
}
