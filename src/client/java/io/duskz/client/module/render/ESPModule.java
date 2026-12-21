package io.duskz.client.module.render;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import net.minecraft.entity.Entity;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Box;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ColorSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.gui.Render2D;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Mc;
import io.duskz.client.util.Proj;

/**
 * 2D projected ESP boxes for players (and optional chest/item markers).
 * Ported from Mochi ESPModule, rendered in screen space.
 */
public class ESPModule extends Module {
	private final BooleanSetting players = new BooleanSetting("Players", true);
	private final BooleanSetting chests = new BooleanSetting("Chests", false);
	private final BooleanSetting items = new BooleanSetting("Items", false);
	private final BooleanSetting showSelf = new BooleanSetting("Show Self", false);
	private final NumberSetting range = new NumberSetting("Range", 16.0, 128.0, 64.0, 4.0);
	private final ColorSetting playerColor = new ColorSetting("Player Color", 0xFF5555);
	private final ColorSetting friendColor = new ColorSetting("Friend Color", 0x55FF55);
	private final ColorSetting chestColor = new ColorSetting("Chest Color", 0xFFAA00);

	private final List<BlockPos> chestCache = new ArrayList<>();
	private long lastChestScan;

	public ESPModule() {
		super("ESP", "Draws boxes around players through walls.", ModuleCategory.RENDER);
		addSettings(this.players, this.chests, this.items, this.showSelf, this.range, this.playerColor, this.friendColor, this.chestColor);
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		if (this.chests.getValue() && tickCount() - this.lastChestScan > 60) {
			this.lastChestScan = tickCount();
			scanChests();
		}
	}

	private void scanChests() {
		this.chestCache.clear();
		var player = Mc.player();
		var world = Mc.world();
		if (player == null || world == null) {
			return;
		}
		int r = (int) Math.min(32, this.range.getValue());
		BlockPos center = player.getBlockPos();
		for (int dx = -r; dx <= r; dx++) {
			for (int dz = -r; dz <= r; dz++) {
				for (int dy = -8; dy <= 8; dy++) {
					BlockPos pos = center.add(dx, dy, dz);
					if (!world.isChunkLoaded(pos)) {
						continue;
					}
					var block = world.getBlockState(pos).getBlock();
					if (block == Blocks.CHEST || block == Blocks.TRAPPED_CHEST || block == Blocks.ENDER_CHEST) {
						this.chestCache.add(pos.toImmutable());
					}
				}
			}
		}
	}

	@Override
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
		MinecraftClient client = Mc.mc();
		if (client == null || client.player == null || client.world == null) {
			return;
		}
		double maxDist = this.range.getValue();
		FriendsModule friends = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);

		if (this.players.getValue()) {
			for (PlayerEntity p : client.world.getPlayers()) {
				if (p == client.player && !this.showSelf.getValue()) {
					continue;
				}
				if (client.player.distanceTo(p) > maxDist) {
					continue;
				}
				boolean friend = friends != null && io.duskz.client.core.ModuleManager.getInstance().isFriend(p);
				int color = friend ? this.friendColor.getColor() : this.playerColor.getColor();
				drawBox(context, p.getBoundingBox(), color);
			}
		}
		if (this.items.getValue()) {
			for (Entity e : client.world.getEntities()) {
				if (e instanceof ItemEntity item && client.player.distanceTo(e) <= maxDist) {
					drawMarker(context, e.getSyncedPos(), 0xFFFFFFFF, item.getStack().getCount() > 1 ? String.valueOf(item.getStack().getCount()) : null);
				}
			}
		}
		if (this.chests.getValue()) {
			for (BlockPos pos : this.chestCache) {
				if (client.player.getSyncedPos().squaredDistanceTo(pos.toCenterPos()) > maxDist * maxDist) {
					continue;
				}
				drawBox(context, new Box(pos.getX(), pos.getY(), pos.getZ(), pos.getX() + 1, pos.getY() + 1, pos.getZ() + 1), this.chestColor.getColor());
			}
		}
	}

	private void drawBox(DrawContext context, Box box, int color) {
		double[] rect = Proj.projectBox(box);
		if (rect == null) {
			return;
		}
		int x1 = (int) Math.floor(rect[0]);
		int y1 = (int) Math.floor(rect[1]);
		int x2 = (int) Math.ceil(rect[2]);
		int y2 = (int) Math.ceil(rect[3]);
		if (x2 - x1 < 2 || y2 - y1 < 3) {
			return;
		}
		context.fill(x1, y1, x2, y1 + 1, color);
		context.fill(x1, y2 - 1, x2, y2, color);
		context.fill(x1, y1, x1 + 1, y2, color);
		context.fill(x2 - 1, y1, x2, y2, color);
	}

	private void drawMarker(DrawContext context, net.minecraft.util.math.Vec3d pos, int color, String label) {
		Proj.Projected p = Proj.project(pos);
		if (p == null) {
			return;
		}
		int x = (int) p.x;
		int y = (int) p.y;
		context.fill(x - 2, y - 2, x + 3, y + 3, color);
		if (label != null && Mc.mc() != null) {
			context.drawText(Mc.mc().textRenderer, label, x + 4, y - 3, color, true);
		}
	}
}
