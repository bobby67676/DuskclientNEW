package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.screen.ingame.HandledScreen;
import net.minecraft.client.input.MouseButtonEvent;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.misc.MouseTweaksModule;

/** Right-click pick-up-whole-stack tweak for handled screens. */
@Mixin(HandledScreen.class)
public abstract class HandledScreenMixin extends Screen {
	protected HandledScreenMixin() {
		super(null);
	}

	@Inject(method = "mouseClicked", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$mouseTweaks(MouseButtonEvent event, boolean doubled, CallbackInfoReturnable<Boolean> cir) {
		ModuleManager manager = ModuleManager.getInstance();
		MinecraftClient client = MinecraftClient.getInstance();
		if (manager == null || client == null || client.player == null) {
			return;
		}
		MouseTweaksModule tweaks = manager.get(MouseTweaksModule.class);
		if (tweaks == null || !tweaks.isEnabled()) {
			return;
		}
		Slot slot = ((HandledScreenAccessor) (Object) this).duskz$getFocusedSlot();
		if (slot == null || !slot.hasStack()) {
			return;
		}
		var handler = client.player.currentScreenHandler;
		if (handler == null) {
			return;
		}
		int button = event.buttonInfo().button();
		boolean cursorEmpty = handler.getCursorStack().isEmpty();
		// RMB Tweak: right-click a stack with an empty cursor picks up the whole stack.
		if (button == 1 && tweaks.isRmbTweak() && cursorEmpty) {
			handler.clickSlot(slot.id, 0, SlotActionType.PICKUP, client.player);
			cir.setReturnValue(true);
			return;
		}
		// LMB Tweak With Item: left-clicking a matching stack merges everything (fast path).
		if (button == 0 && tweaks.isLmbWithItem() && !cursorEmpty
			&& net.minecraft.item.ItemStack.areItemsEqual(slot.getStack(), handler.getCursorStack())) {
			handler.clickSlot(slot.id, 0, SlotActionType.PICKUP, client.player);
			cir.setReturnValue(true);
		}
	}
}
