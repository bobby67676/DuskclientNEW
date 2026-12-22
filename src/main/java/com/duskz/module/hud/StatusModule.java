package com.duskz.module.hud;

import com.duskz.module.Anchor;
import com.duskz.module.HudModule;
import com.duskz.util.Draw;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;

public class StatusModule extends HudModule {
	public StatusModule() {
		super("Status", "Shows your health and hunger as bars");
		this.setEnabled(true);
	}

	@Override
	public Anchor getAnchor() {
		return Anchor.TOP_LEFT;
	}

	@Override
	public int getWidth(Minecraft minecraft) {
		return 102;
	}

	@Override
	public int getHeight(Minecraft minecraft) {
		return Draw.LINE + 12;
	}

	@Override
	public void render(GuiGraphics graphics, Minecraft minecraft, int x, int y) {
		Draw.panel(graphics, x, y, this.getWidth(minecraft), this.getHeight(minecraft));

		float health = minecraft.player == null ? 0.0F : minecraft.player.getHealth();
		float maxHealth = minecraft.player == null ? 20.0F : Math.max(1.0F, minecraft.player.getMaxHealth());
		int food = minecraft.player == null ? 0 : minecraft.player.getFoodData().getFoodLevel();

		Draw.text(graphics, minecraft.font, "HP", x + 6, y + 3, Draw.TEXT_DIM);
		Draw.bar(graphics, x + 22, y + 5, this.getWidth(minecraft) - 30, 5, health / maxHealth, 0xFFEF4444);

		Draw.text(graphics, minecraft.font, "FOOD", x + 6, y + 10, Draw.TEXT_DIM);
		Draw.bar(graphics, x + 32, y + 12, this.getWidth(minecraft) - 40, 5, food / 20.0F, 0xFFF59E0B);
	}
}
