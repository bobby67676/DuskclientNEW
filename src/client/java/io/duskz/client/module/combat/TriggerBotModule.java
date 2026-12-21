package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.entity.Entity;
import net.minecraft.entity.LivingEntity;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.item.ItemStack;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.module.misc.FriendsModule;
import io.duskz.client.util.Inv;
import io.duskz.client.util.Mc;

/**
 * Automatically attacks the entity under the crosshair once the attack cooldown
 * is ready. Ported from Mochi TriggerBotModule ("Automatically attacking
 * opponents you're looking at").
 */
public class TriggerBotModule extends Module {
	private final BooleanSetting weaponOnly = new BooleanSetting("Weapon Only", false);
	private final BooleanSetting onlyCrits = new BooleanSetting("Only Crits", false);
	private final BooleanSetting playersOnly = new BooleanSetting("Players Only", true);
	private final BooleanSetting hitInvisible = new BooleanSetting("Hit Invisible Players", false);
	private final BooleanSetting ignoreShields = new BooleanSetting("Ignore Shields", false);
	private final BooleanSetting unshield = new BooleanSetting("Unshield", false);
	private final NumberSetting minCooldown = new NumberSetting("Min Cooldown %", 50.0, 100.0, 95.0, 1.0);
	private final NumberSetting maxRange = new NumberSetting("Max Range", 3.0, 6.0, 4.5, 0.1);

	private int pendingRestoreSlot = -1;
	private int restoreTicks;

	public TriggerBotModule() {
		super("Trigger Bot", "Automatically attacking opponents you're looking at.", ModuleCategory.COMBAT);
		addSettings(this.weaponOnly, this.onlyCrits, this.playersOnly, this.hitInvisible, this.ignoreShields, this.unshield, this.minCooldown, this.maxRange);
	}

	@Override
	public void onDisable() {
		this.pendingRestoreSlot = -1;
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.pendingRestoreSlot >= 0) {
			if (--this.restoreTicks <= 0) {
				Inv.selectSlot(player, this.pendingRestoreSlot);
				this.pendingRestoreSlot = -1;
			}
			return;
		}
		if (Mc.mc().currentScreen != null) {
			return;
		}
		if (this.weaponOnly.getValue() && !Inv.isWeapon(player.getMainHandStack())) {
			return;
		}
		float cooldown = player.getAttackCooldownProgress(0.5f);
		if (cooldown < this.minCooldown.getValue() / 100.0f) {
			return;
		}
		Entity target = Mc.crosshairEntity();
		if (!(target instanceof LivingEntity living) || target == player) {
			return;
		}
		if (this.playersOnly.getValue() && !(target instanceof PlayerEntity)) {
			return;
		}
		boolean invisible = target.isInvisible() || (target instanceof PlayerEntity pe && pe.isInvisibleTo(player));
		if (invisible && !this.hitInvisible.getValue()) {
			return;
		}
		if (player.distanceTo(target) > this.maxRange.floatValue()) {
			return;
		}
		if (this.onlyCrits.getValue()) {
			boolean falling = player.getVelocity().y < -0.05 && !player.isOnGround();
			boolean sprinting = player.isSprinting();
			if (!falling || sprinting) {
				return;
			}
		}
		FriendsModule friendsMod = io.duskz.client.core.ModuleManager.getInstance().get(FriendsModule.class);
		if (friendsMod != null && friendsMod.shouldIgnoreFriends() && io.duskz.client.core.ModuleManager.getInstance().isFriend(target)) {
			return;
		}

		// Unshield: swap to an axe for one hit when the target is blocking.
		boolean blocking = living.isBlocking();
		if (blocking && !this.ignoreShields.getValue() && this.unshield.getValue()) {
			int axeSlot = Inv.findInHotbar(player, s -> s.getItem().toString().contains("AXE") || isAxe(s));
			if (axeSlot >= 0 && axeSlot != Inv.selectedSlot(player)) {
				this.pendingRestoreSlot = Inv.selectedSlot(player);
				this.restoreTicks = 2;
				Inv.selectSlot(player, axeSlot);
			}
		} else if (blocking && !this.ignoreShields.getValue()) {
			return;
		}

		Inv.attackEntity(player, target);
		AimAssistModule.touchLastTarget(target);
	}

	private boolean isAxe(ItemStack stack) {
		String key = stack.getItem().getTranslationKey();
		return key.contains("axe");
	}

	/** Keeps Items referenced for potential axe checks without hard item-class coupling. */
	@SuppressWarnings("unused")
	private static final ItemStack[] AXE_HINT = {new ItemStack(Items.IRON_AXE)};

	/** Called by modules that land attacks so Target HUD/ESP can track the victim. */
	public static void noteAttack(Entity target) {
		AimAssistModule.touchLastTarget(target);
	}
}
