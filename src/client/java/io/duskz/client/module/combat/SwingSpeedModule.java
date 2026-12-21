package io.duskz.client.module.combat;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.NumberSetting;

/**
 * Scales the hand-swing animation speed (LivingEntity.getHandSwingDuration
 * mixin). Ported from Mochi SwingSpeedModule.
 */
public class SwingSpeedModule extends Module {
	private final NumberSetting swingSpeed = new NumberSetting("Swing Speed", 0.5, 5.0, 1.5, 0.1);

	public SwingSpeedModule() {
		super("Swing Speed", "Changes how fast your hand swings.", ModuleCategory.COMBAT);
		addSettings(this.swingSpeed);
	}

	public float speedMultiplier() {
		return this.swingSpeed.floatValue();
	}
}
