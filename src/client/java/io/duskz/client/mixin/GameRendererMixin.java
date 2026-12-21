package io.duskz.client.mixin;

import net.minecraft.client.render.GameRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.render.NoHurtCamModule;
import io.duskz.client.module.render.NoRenderModule;

/** Cancels the hurt camera tilt when No Hurt Cam / No Render is on. */
@Mixin(GameRenderer.class)
public abstract class GameRendererMixin {
	@Inject(method = "bobHurt", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$noHurtCam(MatrixStack matrices, float tickDelta, CallbackInfo ci) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		NoHurtCamModule noHurtCam = manager.get(NoHurtCamModule.class);
		if (noHurtCam != null && noHurtCam.isEnabled()) {
			ci.cancel();
			return;
		}
		NoRenderModule noRender = manager.get(NoRenderModule.class);
		if (noRender != null && noRender.isHurtCamEnabled()) {
			ci.cancel();
		}
	}
}
