package io.duskz.client.module.player;

import net.minecraft.client.network.ClientPlayerEntity;
import net.minecraft.client.sound.PositionedSoundInstance;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.sound.SoundCategory;
import net.minecraft.sound.SoundEvents;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.Notifications;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Plays a sound + notification when Speed/Strength expires. Ported from Mochi ReBuffNotifierModule. */
public class ReBuffNotifierModule extends Module {
	private final BooleanSetting soundAlert = new BooleanSetting("Sound Alert", true);
	private final BooleanSetting showNotification = new BooleanSetting("Show Notification", true);
	private final NumberSetting volume = new NumberSetting("Volume", 0.1, 2.0, 1.0, 0.1);

	private boolean hadSpeed;
	private boolean hadStrength;
	private boolean primed;

	public ReBuffNotifierModule() {
		super("Re-buff Notifier", "Plays a sound when speed or strength effects expire.", ModuleCategory.PLAYER);
		addSettings(this.soundAlert, this.showNotification, this.volume);
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			this.primed = false;
			return;
		}
		boolean speed = player.getStatusEffect(StatusEffects.SPEED) != null;
		boolean strength = player.getStatusEffect(StatusEffects.STRENGTH) != null;
		if (this.primed) {
			if (this.hadSpeed && !speed) {
				notify("Speed expired");
			}
			if (this.hadStrength && !strength) {
				notify("Strength expired");
			}
		}
		this.hadSpeed = speed;
		this.hadStrength = strength;
		this.primed = true;
	}

	private void notify(String text) {
		if (this.showNotification.getValue()) {
			Notifications.push("Re-buff", text);
		}
		if (this.soundAlert.getValue() && Mc.mc() != null && Mc.mc().getSoundManager() != null) {
			Mc.mc().getSoundManager().play(new PositionedSoundInstance(
				SoundEvents.NOTE_BLOCK_PLING, SoundCategory.MASTER, this.volume.floatValue(), 1.2f));
		}
	}
}
