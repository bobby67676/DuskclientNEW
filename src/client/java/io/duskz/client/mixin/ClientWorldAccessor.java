package io.duskz.client.mixin;

import net.minecraft.client.world.ClientWorld;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the client world properties (Ambience time/weather). */
@Mixin(ClientWorld.class)
public interface ClientWorldAccessor {
	@Accessor("clientWorldProperties")
	ClientWorld.Properties duskz$getProperties();
}
