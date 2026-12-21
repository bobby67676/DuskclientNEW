package io.duskz.client.module.combat;

import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.item.Items;
import net.minecraft.util.Hand;
import net.minecraft.util.hit.BlockHitResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.math.Direction;
import net.minecraft.util.math.Vec3d;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Places obsidian where you look, places a crystal on it and breaks it,
 * repeating for the configured number of cycles. Ported from Mochi
 * AutoHitCrystalModule. Activation module: press its bind to run the cycles.
 */
public class AutoHitCrystalModule extends Module {
	private final NumberSetting cyclesSetting = new NumberSetting("Cycles", 1.0, 10.0, 3.0, 1.0);
	private final BooleanSetting fastBreak = new BooleanSetting("Fast Break", true);
	private final BooleanSetting switchBack = new BooleanSetting("Switch Back", true);

	private int state; // 0 idle, 1 place obsidian, 2 place crystal, 3 break
	private int cyclesLeft;
	private int waitTicks;
	private int savedSlot = -1;
	private BlockPos basePos;

	public AutoHitCrystalModule() {
		super("Auto Hit Crystal", "Places obsidian, then places and breaks crystals on it from where you look.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.cyclesSetting, this.fastBreak, this.switchBack);
	}

	@Override
	public void onActivate() {
		if (!Mc.inGame()) {
			return;
		}
		this.cyclesLeft = this.cyclesSetting.intValue();
		this.state = 1;
		this.waitTicks = 0;
	}

	@Override
	public void onTick() {
		if (this.state == 0 || !Mc.inGame()) {
			return;
		}
		var player = Mc.player();
		var world = Mc.world();
		if (this.waitTicks > 0) {
			this.waitTicks--;
			return;
		}
		switch (this.state) {
			case 1 -> {
				var cross = Mc.crosshairBlock();
				if (cross == null) {
					this.state = 0;
					return;
				}
				int slot = Inv.findInHotbar(player, s -> s.isOf(Items.OBSIDIAN));
				if (slot < 0) {
					this.state = 0;
					return;
				}
				this.savedSlot = Inv.selectedSlot(player);
				Inv.selectSlot(player, slot);
				Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, cross);
				this.basePos = cross.getBlockPos().offset(cross.getSide());
				this.state = 2;
				this.waitTicks = 1;
			}
			case 2 -> {
				if (this.basePos == null) {
					this.state = 0;
					return;
				}
				int slot = Inv.findInHotbar(player, s -> s.isOf(Items.END_CRYSTAL));
				if (slot < 0) {
					finish();
					return;
				}
				Inv.selectSlot(player, slot);
				Vec3d hitPos = Vec3d.ofCenter(this.basePos).add(0, 0.5, 0);
				Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, new BlockHitResult(hitPos, Direction.UP, this.basePos, false));
				this.state = 3;
				this.waitTicks = this.fastBreak.getValue() ? 0 : 1;
			}
			case 3 -> {
				EndCrystalEntity best = null;
				double bestD = Double.MAX_VALUE;
				for (Entity e : world.getEntities()) {
					if (e instanceof EndCrystalEntity c) {
						double d = c.getSyncedPos().squaredDistanceTo(this.basePos == null ? player.getSyncedPos() : Vec3d.ofCenter(this.basePos));
						if (d < bestD) {
							bestD = d;
							best = c;
						}
					}
				}
				if (best != null && bestD < 16.0) {
					Inv.attackEntity(player, best);
				}
				this.cyclesLeft--;
				if (this.cyclesLeft > 0) {
					this.state = 1;
					this.waitTicks = 1;
				} else {
					finish();
				}
			}
			default -> this.state = 0;
		}
	}

	private void finish() {
		this.state = 0;
		this.basePos = null;
		if (this.switchBack.getValue() && this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
