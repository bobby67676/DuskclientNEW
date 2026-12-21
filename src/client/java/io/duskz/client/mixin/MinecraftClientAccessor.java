package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

/**
 * Accessor for the block-breaking cooldown (No Break Delay). The field has
 * no Yarn name in 1.21.11 build.5; its intermediary name is field_1770.
 */
@Mixin(MinecraftClient.class)
public interface MinecraftClientAccessor {
	@Accessor("field_1770")
	int duskz$getBlockBreakingCooldown();

	@Accessor("field_1770")
	void duskz$setBlockBreakingCooldown(int value);
}
