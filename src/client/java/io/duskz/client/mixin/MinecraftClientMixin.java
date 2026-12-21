package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.util.hit.HitResult;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.combat.AntiMissModule;

/** Cancels attacks into thin air when Anti Miss is enabled. */
@Mixin(MinecraftClient.class)
public abstract class MinecraftClientMixin {
	@Inject(method = "doAttack", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$antiMiss(CallbackInfoReturnable<Boolean> cir) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		AntiMissModule antiMiss = manager.get(AntiMissModule.class);
		if (antiMiss == null || !antiMiss.isEnabled()) {
			return;
		}
		MinecraftClient client = (MinecraftClient) (Object) this;
		if (client.player != null && client.crosshairTarget != null
			&& client.crosshairTarget.getType() == HitResult.Type.MISS) {
			cir.setReturnValue(false);
		}
	}
}
