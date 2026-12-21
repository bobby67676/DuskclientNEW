package io.duskz.client.mixin;

import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the raining flag on client world properties (Ambience weather). */
@Mixin(ClientWorld.Properties.class)
public interface ClientWorldPropertiesAccessor {
	@Accessor("raining")
	void duskz$setRaining(boolean raining);
}
