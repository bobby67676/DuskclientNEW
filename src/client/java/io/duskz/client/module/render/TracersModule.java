package io.duskz.client.module.render;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.player.PlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/** Lines from the bottom-center of the screen to nearby players. Ported from Anubis TracersModule. */
public class TracersModule extends Module {
	private final NumberSetting range = new NumberSetting("Range", 8.0, 128.0, 64.0, 4.0);
	private final ColorSetting playerColor = new ColorSetting("Player Color", 0x8B5CF6);
	private final ColorSetting friendColor = new ColorSetting("Friend Color", 0x55FF55);

	public TracersModule() {
		super("Tracers", "Draws lines to players.", ModuleCategory.RENDER);
		addSettings(this.range, this.playerColor, this.friendColor);
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		int sw = client.getWindow().getScaledWidth();
		int sh = client.getWindow().getScaledHeight();
		int ox = sw / 2;
		int oy = sh;
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
		for (PlayerEntity p : client.world.getPlayers()) {
			if (p == client.player) {
				continue;
			}
			if (client.player.distanceTo(p) > this.range.getValue()) {
				continue;
			}
			Proj.Projected proj = Proj.project(p.getSyncedPos().add(0, p.getBoundingBox().getLengthY() / 2.0, 0));
			if (proj == null) {
				continue;
			}
			boolean friend = friends != null && io.duskz.client.core.ModuleManager.getInstance().isFriend(p);
			int color = friend ? this.friendColor.getColor() : this.playerColor.getColor();
			double dx = proj.x - ox;
			double dy = proj.y - oy;
			double len = Math.sqrt(dx * dx + dy * dy);
			if (len < 4) {
				continue;
			}
			float angle = (float) Math.atan2(dy, dx);
			var matrices = context.getMatrices();
			matrices.pushMatrix();
			matrices.translate((float) ox, (float) oy);
			matrices.rotate(angle);
			context.fill(0, -1, (int) len, 0, color);
			matrices.popMatrix();
		}
	}
}
