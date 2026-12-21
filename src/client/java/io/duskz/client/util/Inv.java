package io.duskz.client.util;

import java.util.function.Predicate;
import net.minecraft.block.BlockState;
import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.FoodComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.util.Hand;
import net.minecraft.util.collection.DefaultedList;

/**
 * Inventory helpers shared by player/combat modules.
 *
 * Main-inventory indices: 0-8 hotbar, 9-35 main. In the player screen handler the
 * slots are: 9-35 main, 36-44 hotbar, 45 offhand, 5-8 armor (helmet..boots).
 */
public final class Inv {
	public static final int OFFHAND_SCREEN_SLOT = 45;
	public static final int CHESTPLATE_SCREEN_SLOT = 6;

	private Inv() {
	}

	public static DefaultedList<ItemStack> mainStacks(ClientPlayerEntity player) {
		return player.getInventory().getMainStacks();
	}

	public static ItemStack mainStack(ClientPlayerEntity player, int mainIndex) {
		if (player == null || mainIndex < 0 || mainIndex >= 36) {
			return ItemStack.EMPTY;
		}
		return mainStacks(player).get(mainIndex);
	}

	public static int selectedSlot(ClientPlayerEntity player) {
		return player.getInventory().getSelectedSlot();
	}

	public static void selectSlot(ClientPlayerEntity player, int hotbarSlot) {
		if (player == null || hotbarSlot < 0 || hotbarSlot > 8) {
			return;
		}
		player.getInventory().setSelectedSlot(hotbarSlot);
	}

	public static int screenSlotForMain(int mainIndex) {
		return mainIndex < 9 ? 36 + mainIndex : mainIndex;
	}

	/** First main-inventory index whose stack matches, or -1. */
	public static int findInMain(ClientPlayerEntity player, Predicate<ItemStack> predicate) {
		if (player == null) {
			return -1;
		}
		DefaultedList<ItemStack> stacks = mainStacks(player);
		for (int i = 0; i < stacks.size(); i++) {
			ItemStack s = stacks.get(i);
			if (s != null && !s.isEmpty() && predicate.test(s)) {
				return i;
			}
		}
		return -1;
	}

	/** First hotbar index (0-8) whose stack matches, or -1. */
	public static int findInHotbar(ClientPlayerEntity player, Predicate<ItemStack> predicate) {
		if (player == null) {
			return -1;
		}
		DefaultedList<ItemStack> stacks = mainStacks(player);
		for (int i = 0; i < 9 && i < stacks.size(); i++) {
			ItemStack s = stacks.get(i);
			if (s != null && !s.isEmpty() && predicate.test(s)) {
				return i;
			}
		}
		return -1;
	}

	public static int countInMain(ClientPlayerEntity player, Item item) {
		if (player == null) {
			return 0;
		}
		int total = 0;
		for (ItemStack s : mainStacks(player)) {
			if (s != null && s.isOf(item)) {
				total += s.getCount();
			}
		}
		if (player.getOffHandStack().isOf(item)) {
			total += player.getOffHandStack().getCount();
		}
		return total;
	}

	public static boolean isSword(ItemStack stack) {
		if (stack == null || stack.isEmpty()) {
			return false;
		}
		var item = stack.getItem();
		return item == net.minecraft.item.Items.WOODEN_SWORD || item == net.minecraft.item.Items.STONE_SWORD
			|| item == net.minecraft.item.Items.COPPER_SWORD || item == net.minecraft.item.Items.GOLDEN_SWORD
			|| item == net.minecraft.item.Items.IRON_SWORD || item == net.minecraft.item.Items.DIAMOND_SWORD
			|| item == net.minecraft.item.Items.NETHERITE_SWORD;
	}

	public static boolean isAxe(ItemStack stack) {
		return stack != null && !stack.isEmpty() && stack.getItem() instanceof net.minecraft.item.AxeItem;
	}

	public static boolean isPickaxe(ItemStack stack) {
		if (stack == null || stack.isEmpty()) {
			return false;
		}
		var item = stack.getItem();
		return item == net.minecraft.item.Items.WOODEN_PICKAXE || item == net.minecraft.item.Items.STONE_PICKAXE
			|| item == net.minecraft.item.Items.COPPER_PICKAXE || item == net.minecraft.item.Items.GOLDEN_PICKAXE
			|| item == net.minecraft.item.Items.IRON_PICKAXE || item == net.minecraft.item.Items.DIAMOND_PICKAXE
			|| item == net.minecraft.item.Items.NETHERITE_PICKAXE;
	}

	public static boolean isWeapon(ItemStack stack) {
		return stack != null && !stack.isEmpty() && stack.get(DataComponentTypes.WEAPON) != null;
	}

	public static boolean isFood(ItemStack stack) {
		if (stack == null || stack.isEmpty()) {
			return false;
		}
		FoodComponent food = stack.get(DataComponentTypes.FOOD);
		return food != null;
	}

	public static float destroySpeed(ItemStack stack, BlockState state) {
		if (stack == null || stack.isEmpty() || state == null) {
			return 1.0f;
		}
		return stack.getMiningSpeedMultiplier(state);
	}

	/** True when the click cursor currently holds nothing (required before cursor swaps). */
	public static boolean cursorEmpty(ClientPlayerEntity player) {
		return player == null || player.currentScreenHandler == null || player.currentScreenHandler.getCursorStack().isEmpty();
	}

	private static void click(ClientPlayerEntity player, int screenSlot) {
		if (player == null || player.currentScreenHandler == null || Mc.mc() == null || Mc.mc().interactionManager == null) {
			return;
		}
		Mc.mc().interactionManager.onSlotClick(player.currentScreenHandler.syncId, screenSlot, 0, SlotActionType.PICKUP, player);
	}

	/** Swaps two screen-handler slots using the cursor. Cursor must be empty. */
	public static void swapScreenSlots(ClientPlayerEntity player, int slotA, int slotB) {
		if (player == null || slotA == slotB || !cursorEmpty(player)) {
			return;
		}
		click(player, slotA);
		click(player, slotB);
		click(player, slotA);
	}

	/** Swaps two main-inventory indices using the cursor. Cursor must be empty. */
	public static void swapMainSlots(ClientPlayerEntity player, int mainA, int mainB) {
		swapScreenSlots(player, screenSlotForMain(mainA), screenSlotForMain(mainB));
	}

	/** Moves a stack from the offhand into a main slot (or back) via cursor swap with the offhand. */
	public static void swapWithOffhand(ClientPlayerEntity player, int mainIndex) {
		swapScreenSlots(player, OFFHAND_SCREEN_SLOT, screenSlotForMain(mainIndex));
	}

	public static void useItem(ClientPlayerEntity player, Hand hand) {
		if (player == null || Mc.mc() == null || Mc.mc().interactionManager == null) {
			return;
		}
		Mc.mc().interactionManager.interactItem(player, hand);
	}

	public static void attackEntity(ClientPlayerEntity player, net.minecraft.entity.Entity target) {
		if (player == null || target == null || Mc.mc() == null || Mc.mc().interactionManager == null) {
			return;
		}
		Mc.mc().interactionManager.attackEntity(player, target);
		player.swingHand(Hand.MAIN_HAND);
	}

	public static PlayerInventory inventory(ClientPlayerEntity player) {
		return player == null ? null : player.getInventory();
	}
}
