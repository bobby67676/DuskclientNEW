package io.duskz.client.module.combat;

import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Places a cobweb at a nearby enemy's feet while you are hitting them.
 * Ported from Mochi HitCobModule.
 */
public class HitCobModule extends Module {
	private final NumberSetting range = new NumberSetting("Range", 1.0, 4.5, 3.2, 0.1);
	private final NumberSetting delayTicks = new NumberSetting("Delay (ticks)", 0.0, 20.0, 2.0, 1.0);

	private LivingEntity lastTarget;
	private int lastHurtTime;
	private long lastPlaceTick = -100;

	public HitCobModule() {
		super("Hit Cob", "Cobwebs enemies you are hitting.", ModuleCategory.COMBAT);
		addSettings(this.range, this.delayTicks);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null || Mc.world() == null || Mc.mc().interactionManager == null) {
			return;
		}
		LivingEntity target = Mc.crosshairEntity() instanceof LivingEntity le ? le : null;
		if (target == null || target == player || !(target instanceof PlayerEntity)
			|| player.distanceTo(target) > this.range.getValue()) {
			this.lastTarget = null;
			this.lastHurtTime = 0;
			return;
		}
		boolean justHit = target.hurtTime > 0 && (this.lastTarget != target || this.lastHurtTime == 0);
		this.lastTarget = target;
		this.lastHurtTime = target.hurtTime;
		if (!justHit || tickCount() - this.lastPlaceTick < this.delayTicks.getValue()) {
			return;
		}
		int slot = Inv.findInHotbar(player, s -> s.isOf(Items.COBWEB));
		if (slot < 0) {
			return;
		}
		int selected = Inv.selectedSlot(player);
		Inv.selectSlot(player, slot);
		var feet = target.getBlockPos();
		var support = feet.down();
		var supportState = Mc.world().getBlockState(support);
		BlockHitResult hit;
		if (!supportState.isAir() && !supportState.isReplaceable()) {
			hit = new BlockHitResult(Vec3d.ofCenter(feet), Direction.DOWN, support, false);
		} else {
			hit = new BlockHitResult(Vec3d.ofCenter(feet), Direction.UP, feet, false);
		}
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		Inv.selectSlot(player, selected);
		this.lastPlaceTick = tickCount();
	}
}
