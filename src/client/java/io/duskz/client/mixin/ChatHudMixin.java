package io.duskz.client.mixin;

import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.text.Text;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.module.misc.AutoPlayModule;
import io.duskz.client.module.misc.NickModule;

/** Feeds chat messages to Auto Play and rewrites your name when Nick is on. */
@Mixin(ChatHud.class)
public abstract class ChatHudMixin {
	private static boolean duskz$applyingNick;

	@Inject(method = "addMessage", at = @At("HEAD"), cancellable = true, require = 0)
	private void duskz$onChatMessage(Text message, CallbackInfo ci) {
		if (duskz$applyingNick || message == null) {
			return;
		}
		String original = message.getString();
		AutoPlayModule.onChatMessage(original);
		ModuleManager manager = ModuleManager.getInstance();
		if (manager == null) {
			return;
		}
		NickModule nick = manager.get(NickModule.class);
		if (nick == null || !nick.isEnabled()) {
			return;
		}
		String changed = nick.applyNick(original);
		if (!changed.equals(original)) {
			duskz$applyingNick = true;
			try {
				((ChatHud) (Object) this).addMessage(Text.literal(changed));
			} finally {
				duskz$applyingNick = false;
			}
			ci.cancel();
		}
	}
}
