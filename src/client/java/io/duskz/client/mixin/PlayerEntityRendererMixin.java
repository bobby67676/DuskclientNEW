package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.render.entity.PlayerEntityRenderer;
import net.minecraft.entity.player.PlayerEntity;
import net.minecraft.util.Identifier;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.misc.CapesModule;

/** Supplies the custom DuskZ cape texture when the Capes module is on. */
@Mixin(PlayerEntityRenderer.class)
public abstract class PlayerEntityRendererMixin {
	@Inject(method = "getCapeTexture", at = @At("RETURN"), cancellable = true, require = 0)
	private void duskz$capeTexture(PlayerEntity player, CallbackInfoReturnable<Identifier> cir) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		CapesModule capes = manager.get(CapesModule.class);
		if (capes == null || !capes.isEnabled()) {
			return;
		}
		if (capes.isOnlySelf()) {
			MinecraftClient client = MinecraftClient.getInstance();
			if (client == null || player != client.player) {
				return;
			}
		}
		cir.setReturnValue(CapesModule.CAPE_TEXTURE);
	}
}
