package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.gui.DuskzTitleScreen;

/** Replaces the vanilla title screen with the DuskZ main menu. */
@Mixin(TitleScreen.class)
public abstract class TitleScreenMixin {
	private static boolean duskz$replaced;

	@Inject(method = "init", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$replaceTitle(CallbackInfo ci) {
		if (duskz$replaced) {
			return;
		}
		duskz$replaced = true;
		try {
			MinecraftClient.getInstance().setScreen(new DuskzTitleScreen());
			ci.cancel();
		} catch (Throwable ignored) {
			// Fall back to the vanilla title screen.
		}
	}
}
