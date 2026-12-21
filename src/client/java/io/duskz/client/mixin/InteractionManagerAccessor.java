package io.duskz.client.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/** Accessor for the block-breaking cooldown (No Break Delay). */
@Mixin(ClientPlayerInteractionManager.class)
public interface InteractionManagerAccessor {
	@Accessor("blockBreakingCooldown")
	int duskz$getBlockBreakingCooldown();

	@Accessor("blockBreakingCooldown")
	void duskz$setBlockBreakingCooldown(int value);
}
