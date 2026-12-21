package io.duskz.client.module.player;

import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityType;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.Notifications;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Allows you to escape armor-stand / chest-minecart traps by discarding them
 * client-side. Ported from Anubis AntiTrapModule (GPL-3.0).
 */
public class AntiTrapModule extends Module {
	private final BooleanSetting removeExisting = new BooleanSetting("Remove Existing", true);
	private final BooleanSetting armorStands = new BooleanSetting("Armor Stands", true);
	private final BooleanSetting chestMinecarts = new BooleanSetting("Chest Minecarts", true);
	private final NumberSetting range = new NumberSetting("Range", 4.0, 64.0, 16.0, 1.0);

	public AntiTrapModule() {
		super("Anti Trap", "Allows you to escape from armor stands and chest minecarts.", ModuleCategory.PLAYER);
		addSettings(this.removeExisting, this.armorStands, this.chestMinecarts, this.range);
	}

	@Override
	public void onEnable() {
		if (this.removeExisting.getValue()) {
			int removed = sweep();
			if (removed > 0) {
				Notifications.push("Anti Trap", "Removed " + removed + (removed == 1 ? " trap entity" : " trap entities"));
			}
		}
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		if (Mc.player().age % 20 == 0) {
			sweep();
		}
	}

	private int sweep() {
		var player = Mc.player();
		var world = Mc.world();
		if (player == null || world == null) {
			return 0;
		}
		int removed = 0;
		double maxD = this.range.getValue();
		for (Entity e : world.getEntities()) {
			if (!isTrap(e)) {
				continue;
			}
			if (e == player || e.hasPassenger(player)) {
				continue;
			}
			if (player.distanceTo(e) > maxD) {
				continue;
			}
			e.remove(Entity.RemovalReason.DISCARDED);
			removed++;
		}
		return removed;
	}

	private boolean isTrap(Entity e) {
		EntityType<?> type = e.getType();
		return (this.armorStands.getValue() && type == EntityType.ARMOR_STAND)
			|| (this.chestMinecarts.getValue() && type == EntityType.CHEST_MINECART);
	}
}
