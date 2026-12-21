package io.duskz.client.module.combat;

import net.minecraft.block.Blocks;
import net.minecraft.client.network.ClientPlayerEntity;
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
import io.duskz.client.util.SilentRot;

/**
 * Silent-rotation respawn anchor macro with a totem shield swap before the
 * explosion. Ported from Mochi SilentSafeAnchorModule (Nether only).
 */
public class SilentSafeAnchorModule extends Module {
	private final NumberSetting rotationSpeed = new NumberSetting("Rotation Speed", 0.1, 1.0, 0.5, 0.05);
	private final BooleanSetting glowstoneShield = new BooleanSetting("Glowstone Shield", true);
	private final NumberSetting shieldDelayMs = new NumberSetting("Shield Delay (ms)", 0.0, 2000.0, 150.0, 10.0);
	private final NumberSetting shieldTimeoutMs = new NumberSetting("Shield Timeout (ms)", 100.0, 5000.0, 1500.0, 50.0);
	private final NumberSetting cooldownMs = new NumberSetting("Cooldown (ms)", 0.0, 5000.0, 600.0, 50.0);
	private final BooleanSetting silentSwap = new BooleanSetting("Silent Swap", true);

	private enum Stage {IDLE, PLACED, CHARGED, SHIELDING, DONE}

	private Stage stage = Stage.IDLE;
	private BlockPos anchorPos;
	private long stageAt;
	private long cooldownUntil;
	private int savedSlot = -1;

	public SilentSafeAnchorModule() {
		super("Silent Safe Anchor", "Silent respawn-anchor macro with a totem shield.", ModuleCategory.COMBAT);
		addSettings(this.rotationSpeed, this.glowstoneShield, this.shieldDelayMs, this.shieldTimeoutMs, this.cooldownMs, this.silentSwap);
	}

	@Override
	public void onDisable() {
		this.stage = Stage.IDLE;
		SilentRot.clear();
		restoreSlot();
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		long now = System.currentTimeMillis();
		if (player == null || Mc.world() == null || Mc.mc().interactionManager == null) {
			this.stage = Stage.IDLE;
			return;
		}
		String dim = Mc.world().getRegistryKey().getValue().getPath();
		if (!dim.contains("nether")) {
			this.stage = Stage.IDLE;
			return;
		}
		switch (this.stage) {
			case IDLE -> {
				if (now < this.cooldownUntil) {
					return;
				}
				startCycle(player, now);
			}
			case PLACED -> {
				if (this.anchorPos != null && Mc.world().getBlockState(this.anchorPos).isOf(Blocks.RESPAWN_ANCHOR)) {
					chargeAnchor(player, now);
				} else {
					this.stage = Stage.IDLE;
				}
			}
			case CHARGED -> {
				if (now - this.stageAt < this.shieldDelayMs.getValue()) {
					return;
				}
				if (this.glowstoneShield.getValue()) {
					shieldSwap(player);
					this.stage = Stage.SHIELDING;
					this.stageAt = now;
				} else {
					explode(player, now);
				}
			}
			case SHIELDING -> {
				if (now - this.stageAt < this.shieldTimeoutMs.getValue()) {
					explode(player, now);
				} else {
					restoreSlot();
					this.stage = Stage.DONE;
					finish(now);
				}
			}
			case DONE -> {
				if (now >= this.cooldownUntil) {
					this.stage = Stage.IDLE;
				}
			}
		}
	}

	private void startCycle(ClientPlayerEntity player, long now) {
		BlockPos target = BlockPos.ofFloored(player.getX(), player.getY() - 1, player.getZ());
		if (!Mc.world().isChunkLoaded(target)) {
			return;
		}
		var belowState = Mc.world().getBlockState(target.down());
		if (belowState.isAir() || belowState.isReplaceable()) {
			return;
		}
		int anchorSlot = Inv.findInMain(player, s -> s.isOf(Items.RESPAWN_ANCHOR));
		if (anchorSlot < 0) {
			return;
		}
		aimSilent(player, Vec3d.ofCenter(target));
		if (anchorSlot < 9) {
			swapTo(player, anchorSlot);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), anchorSlot);
		} else {
			return;
		}
		var hit = new BlockHitResult(Vec3d.ofCenter(target), Direction.UP, target.down(), false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		this.anchorPos = target.toImmutable();
		this.stage = Stage.PLACED;
		this.stageAt = now;
	}

	private void chargeAnchor(ClientPlayerEntity player, long now) {
		int glowSlot = Inv.findInMain(player, s -> s.isOf(Items.GLOWSTONE));
		if (glowSlot < 0) {
			this.stage = Stage.IDLE;
			return;
		}
		aimSilent(player, Vec3d.ofCenter(this.anchorPos));
		if (glowSlot < 9) {
			swapTo(player, glowSlot);
		} else if (Inv.cursorEmpty(player)) {
			Inv.swapMainSlots(player, Inv.selectedSlot(player), glowSlot);
		} else {
			return;
		}
		var hit = new BlockHitResult(Vec3d.ofCenter(this.anchorPos), Direction.UP, this.anchorPos, false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		this.stage = Stage.CHARGED;
		this.stageAt = now;
	}

	private void shieldSwap(ClientPlayerEntity player) {
		if (!this.silentSwap.getValue()) {
			return;
		}
		// Keep a totem in the offhand as a shield while the anchor blows.
		if (player.getOffHandStack().isOf(Items.TOTEM_OF_UNDYING)) {
			return;
		}
		int totem = Inv.findInMain(player, s -> s.isOf(Items.TOTEM_OF_UNDYING));
		if (totem >= 0 && Inv.cursorEmpty(player)) {
			Inv.swapScreenSlots(player, Inv.OFFHAND_SCREEN_SLOT, Inv.screenSlotForMain(totem));
		}
	}

	private void explode(ClientPlayerEntity player, long now) {
		if (this.anchorPos == null) {
			finish(now);
			return;
		}
		aimSilent(player, Vec3d.ofCenter(this.anchorPos));
		var hit = new BlockHitResult(Vec3d.ofCenter(this.anchorPos), Direction.UP, this.anchorPos, false);
		Mc.mc().interactionManager.interactBlock(player, Hand.MAIN_HAND, hit);
		player.swingHand(Hand.MAIN_HAND);
		restoreSlot();
		finish(now);
	}

	private void finish(long now) {
		this.stage = Stage.DONE;
		this.cooldownUntil = now + (long) this.cooldownMs.getValue();
		this.anchorPos = null;
		SilentRot.clear();
	}

	private void aimSilent(ClientPlayerEntity player, Vec3d target) {
		float yaw = Mc.yawTo(player.getEyePos(), target);
		float pitch = Mc.pitchTo(player.getEyePos(), target);
		SilentRot.set(yaw, pitch, tickCount());
	}

	private void swapTo(ClientPlayerEntity player, int slot) {
		if (this.savedSlot < 0) {
			this.savedSlot = Inv.selectedSlot(player);
		}
		Inv.selectSlot(player, slot);
	}

	private void restoreSlot() {
		if (this.savedSlot >= 0 && Mc.player() != null) {
			Inv.selectSlot(Mc.player(), this.savedSlot);
		}
		this.savedSlot = -1;
	}
}
