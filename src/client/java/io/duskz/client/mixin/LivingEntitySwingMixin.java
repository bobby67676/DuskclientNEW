package io.duskz.client.mixin;

import com.llamalad7.mixinextras.injector.ModifyReturnValue;
import net.minecraft.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.combat.SwingSpeedModule;

/** Scales the hand-swing animation duration (Swing Speed module). */
@Mixin(LivingEntity.class)
public abstract class LivingEntitySwingMixin {
	@ModifyReturnValue(method = "getHandSwingDuration", at = @At("RETURN"), require = 0)
	private int duskz$swingSpeed(int original) {
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return original;
		}
		SwingSpeedModule swing = manager.get(SwingSpeedModule.class);
		if (swing == null || !swing.isEnabled()) {
			return original;
		}
		return Math.max(1, Math.round(original / swing.speedMultiplier()));
	}
}
