package io.duskz.client.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessors for LivingEntity internals (No Jump Delay). */
@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
	@Accessor("jumpingCooldown")
	int duskz$getJumpingCooldown();

	@Accessor("jumpingCooldown")
	void duskz$setJumpingCooldown(int cooldown);
}
