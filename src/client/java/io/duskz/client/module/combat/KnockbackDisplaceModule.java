package io.duskz.client.module.combat;

import net.minecraft.client.network.ClientPlayerEntity;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/**
 * Flicks your view sideways the moment you are hit, displacing knockback
 * direction. Ported from Mochi KnockbackDisplaceModule.
 */
public class KnockbackDisplaceModule extends Module {
	private final ModeSetting trigger = new ModeSetting("Trigger", "On Hit", "On Hit", "On Activate");
	private final ModeSetting direction = new ModeSetting("Direction", "Left", "Left", "Right", "Custom");
	private final NumberSetting customOffset = new NumberSetting("Custom Offset", 10.0, 180.0, 90.0, 1.0);
	private final ModeSetting rotation = new ModeSetting("Rotation", "Flick", "Flick", "Snap");
	private final NumberSetting flickSpeed = new NumberSetting("Flick Speed", 0.1, 1.0, 0.7, 0.05);
	private final NumberSetting smoothness = new NumberSetting("Smoothness", 0.0, 1.0, 0.3, 0.05);
	private final BooleanSetting kbHit = new BooleanSetting("KB Hit", true);

	private int lastHurtTime;
	private float pendingYawOffset;

	public KnockbackDisplaceModule() {
		super("Knockback Displace", "Flicks your aim when hit to displace knockback.", ModuleCategory.COMBAT);
		setActivation(true);
		addSettings(this.trigger, this.direction, this.customOffset, this.rotation, this.flickSpeed, this.smoothness, this.kbHit);
	}

	private float offsetDegrees() {
		float mag = this.direction.is("Custom") ? this.customOffset.floatValue() : 90.0f;
		return this.direction.is("Right") ? mag : -mag;
	}

	@Override
	public void onActivate() {
		if (this.trigger.is("On Activate")) {
			this.pendingYawOffset = offsetDegrees();
		}
	}

	@Override
	public void onTick() {
		ClientPlayerEntity player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.trigger.is("On Hit") && this.kbHit.getValue()) {
			if (player.hurtTime > 0 && this.lastHurtTime == 0) {
				this.pendingYawOffset = offsetDegrees();
			}
		}
		this.lastHurtTime = player.hurtTime;
		if (this.pendingYawOffset == 0.0f) {
			return;
		}
		float step;
		if (this.rotation.is("Snap")) {
			step = this.pendingYawOffset;
			this.pendingYawOffset = 0.0f;
			player.setYaw(player.getYaw() + step);
			return;
		}
		float k = this.flickSpeed.floatValue() * (1.0f - this.smoothness.floatValue() * 0.8f);
		step = this.pendingYawOffset * Math.max(0.05f, k);
		player.setYaw(player.getYaw() + step);
		this.pendingYawOffset -= step;
		if (Math.abs(this.pendingYawOffset) < 0.5f) {
			this.pendingYawOffset = 0.0f;
		}
	}
}
