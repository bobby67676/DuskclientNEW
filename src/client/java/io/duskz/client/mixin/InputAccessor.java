package io.duskz.client.mixin;

import net.minecraft.client.input.Input;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the movement vector (GUI Walk / Snap Tap / Move Fix). */
@Mixin(Input.class)
public interface InputAccessor {
	@Accessor("movementVector")
	Vec2f duskz$getMovementVector();

	@Accessor("movementVector")
	void duskz$setMovementVector(Vec2f vector);
}
