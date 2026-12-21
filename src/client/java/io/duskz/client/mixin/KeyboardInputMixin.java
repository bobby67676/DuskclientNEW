package io.duskz.client.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.input.KeyboardInput;
import net.minecraft.util.math.Vec2f;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.gui.ClickGuiScreen;
import io.duskz.client.module.movement.GuiMoveModule;
import io.duskz.client.module.movement.MoveFixModule;
import io.duskz.client.module.movement.SnapTapModule;
import io.duskz.client.util.Mc;

/**
 * Post-tick input fixes: GUI Walk (keep moving in screens), Snap Tap
 * (last-direction priority) and Move Fix (rotate input by the silent-yaw
 * correction). All best-effort with require=0.
 */
@Mixin(KeyboardInput.class)
public abstract class KeyboardInputMixin {
	@Inject(method = "tick", at = @At("RETURN"), require = 0)
	private void duskz$fixInput(CallbackInfo ci) {
		MinecraftClient client = MinecraftClient.getInstance();
		if (client == null || client.player == null || client.options == null) {
			return;
		}
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		InputAccessor input = (InputAccessor) (Object) this;
		Vec2f vector = input.duskz$getMovementVector();
		if (vector == null) {
			return;
		}

		// GUI Walk: recompute the vector from keys while a screen is open.
		boolean screenOpen = client.currentScreen != null && !(client.currentScreen instanceof ClickGuiScreen);
		GuiMoveModule guiMove = manager.get(GuiMoveModule.class);
		if (screenOpen && guiMove != null && guiMove.isEnabled()) {
			float fwd = (client.options.forwardKey.isPressed() ? 1.0f : 0.0f)
				- (client.options.backKey.isPressed() ? 1.0f : 0.0f);
			float strafe = (client.options.leftKey.isPressed() ? 1.0f : 0.0f)
				- (client.options.rightKey.isPressed() ? 1.0f : 0.0f);
			float len = (float) Math.sqrt(fwd * fwd + strafe * strafe);
			vector = len > 1.0f ? new Vec2f(strafe / len, fwd / len) : new Vec2f(strafe, fwd);
		}

		// Snap Tap: both directions held -> last pressed wins.
		SnapTapModule snapTap = manager.get(SnapTapModule.class);
		if (snapTap != null && snapTap.isEnabled()
			&& client.options.forwardKey.isPressed() && client.options.backKey.isPressed()) {
			vector = new Vec2f(vector.x, SnapTapModule.lastDirection);
		}

		// Move Fix: rotate by the silent rotation correction.
		MoveFixModule moveFix = manager.get(MoveFixModule.class);
		if (moveFix != null && moveFix.isEnabled()) {
			float correction = MoveFixModule.correctionDegrees();
			if (Math.abs(correction) > 0.01f) {
				double rad = Math.toRadians(-correction);
				double cos = Math.cos(rad);
				double sin = Math.sin(rad);
				float nx = (float) (vector.x * cos - vector.y * sin);
				float ny = (float) (vector.x * sin + vector.y * cos);
				vector = new Vec2f(nx, ny);
			}
		}

		input.duskz$setMovementVector(vector);
	}
}
