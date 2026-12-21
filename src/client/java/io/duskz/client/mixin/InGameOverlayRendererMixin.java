package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.hud.InGameOverlayRenderer;
import net.minecraft.client.util.math.MatrixStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.render.NoRenderModule;

/** Hides fire / in-wall overlays when No Render asks for it. */
@Mixin(InGameOverlayRenderer.class)
public abstract class InGameOverlayRendererMixin {
	@Inject(method = "renderFireOverlay", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$noFire(DrawContext context, MatrixStack matrices, CallbackInfo ci) {
		if (noRenderFire()) {
			ci.cancel();
		}
	}

	@Inject(method = "renderInWallOverlay", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$noInWall(DrawContext context, MatrixStack matrices, CallbackInfo ci) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		NoRenderModule noRender = manager.get(NoRenderModule.class);
		if (noRender != null && noRender.isPortalEnabled()) {
			ci.cancel();
		}
	}

	private static boolean noRenderFire() {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return false;
		}
		NoRenderModule noRender = manager.get(NoRenderModule.class);
		return noRender != null && noRender.isFireEnabled();
	}
}
