package io.duskz.client.mixin;

import net.minecraft.client.render.Camera;
import net.minecraft.util.math.Vec3d;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the camera position (Freecam). */
@Mixin(Camera.class)
public interface CameraAccessor {
	@Accessor("pos")
	void duskz$setPos(Vec3d pos);

	@Accessor("pos")
	Vec3d duskz$getPos();
}
