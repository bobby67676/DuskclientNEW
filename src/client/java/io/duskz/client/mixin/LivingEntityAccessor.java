package io.duskz.client.mixin;

import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;

/** Marker accessor interface (reserved for LivingEntity fields). */
@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
}
