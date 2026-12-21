package io.duskz.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.module.render.FreecamModule;

/** Moves the camera to the freecam position after the vanilla update. */
@Mixin(Camera.class)
public abstract class CameraMixin {
	@Inject(method = "update", at = @At("RETURN"), require = 0)
	private void duskz$freecam(CallbackInfo ci) {
		if (!FreecamModule.isCameraActive()) {
			return;
		}
		Vec3d pos = FreecamModule.getCameraPos();
		if (pos != null) {
			((CameraAccessor) (Object) this).duskz$setPos(pos);
		}
	}
}
