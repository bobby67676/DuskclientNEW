package com.duskz.mixin;

import com.duskz.module.ZoomModule;

import net.minecraft.client.Camera;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Applies the zoom factor to the camera field of view. */
@Mixin(Camera.class)
public class CameraMixin {
	@Inject(method = "calculateFov", at = @At("HEAD"))
	private void duskz$markApplied(CallbackInfoReturnable<Float> info) {
		ZoomModule.markMixinApplied();
	}

	@Inject(method = "calculateFov", at = @At("RETURN"), cancellable = true)
	private void duskz$applyZoom(CallbackInfoReturnable<Float> info) {
		info.setReturnValue(ZoomModule.modifyFov(info.getReturnValueF()));
	}
}
