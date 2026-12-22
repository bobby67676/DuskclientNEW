package com.duskz.module.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.item.ItemStack;

public class HeldItemModule extends HudModule {
	public HeldItemModule() {
		super("Held Item", "Shows the item in your main hand and its durability");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.BOTTOM_RIGHT;
	}

	private ItemStack stack(Minecraft minecraft) {
		return minecraft.player == null ? ItemStack.EMPTY : minecraft.player.getMainHandItem();
	}

	private String label(Minecraft minecraft) {
		ItemStack stack = this.stack(minecraft);

		if (stack.isEmpty()) {
			return "Empty hand";
		}

		if (stack.getCount() > 1) {
			return stack.getHoverName().getString() + " x" + stack.getCount();
		}

		return stack.getHoverName().getString();
	}

	private boolean damageable(Minecraft minecraft) {
		ItemStack stack = this.stack(minecraft);
		return !stack.isEmpty() && stack.getMaxDamage() > 0;
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return Math.max(72, minecraft.font.width(this.label(minecraft)) + 14);
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return this.damageable(minecraft) ? Draw.LINE + 6 : Draw.LINE;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Draw.panel(graphics, x, y, this.getWidth(minecraft), this.getHeight(minecraft));
		Draw.text(graphics, minecraft.font, this.label(minecraft), x + 6, y + 3, Draw.TEXT);

		if (this.damageable(minecraft)) {
			ItemStack stack = this.stack(minecraft);
			float remaining = 1.0F - (float) stack.getDamageValue() / (float) stack.getMaxDamage();
			Draw.bar(graphics, x + 6, y + Draw.LINE, this.getWidth(minecraft) - 12, 3, remaining, Draw.ACCENT);
		}
	}
}
