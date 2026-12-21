package io.duskz.client.mixin;

import net.minecraft.client.render.RenderTickCounter;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the tick-time (Timer module). */
@Mixin(RenderTickCounter.Dynamic.class)
public interface RenderTickCounterAccessor {
	@Accessor("tickTime")
	float duskz$getTickTime();

	@Accessor("tickTime")
	void duskz$setTickTime(float value);
}
