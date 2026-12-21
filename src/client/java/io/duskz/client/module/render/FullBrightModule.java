package io.duskz.client.module.render;

import net.minecraft.client.option.SimpleOption;
import net.minecraft.entity.effect.StatusEffectInstance;
import net.minecraft.entity.effect.StatusEffects;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.core.setting.ModeSetting;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Removes darkness with gamma and/or night vision. Ported from Mochi FullBrightModule. */
public class FullBrightModule extends Module {
	private final ModeSetting mode = new ModeSetting("Mode", "Both", "Both", "Gamma", "Night Vision");
	private final NumberSetting gammaLevel = new NumberSetting("Gamma Level", 0.1, 1.0, 1.0, 0.05);
	private final BooleanSetting smoothFade = new BooleanSetting("Smooth Fade", true);
	private final NumberSetting fadeDurationMs = new NumberSetting("Fade Duration (ms)", 100.0, 2000.0, 450.0, 50.0);

	private Double previousGamma;
	private long enableTime;
	private boolean appliedNightVision;

	public FullBrightModule() {
		super("Full Bright", "Removes darkness with a smooth light ramp.", ModuleCategory.RENDER);
		addSettings(this.mode, this.gammaLevel, this.smoothFade, this.fadeDurationMs);
	}

	@Override
	public void onEnable() {
		setDisplaySuffix(this.mode.getValue());
		this.enableTime = System.currentTimeMillis();
		if (this.previousGamma == null) {
			try {
				this.previousGamma = (Double) Mc.mc().options.getGamma().getValue();
			} catch (RuntimeException ignored) {
			}
		}
		if (!this.smoothFade.getValue() && !this.mode.is("Night Vision")) {
			applyGamma(this.gammaLevel.floatValue());
		}
	}

	@Override
	public void onDisable() {
		if (this.previousGamma != null) {
			applyGamma(this.previousGamma.floatValue());
		}
		if (this.appliedNightVision && Mc.player() != null) {
			Mc.player().removeStatusEffect(StatusEffects.NIGHT_VISION);
			this.appliedNightVision = false;
		}
	}

	@Override
	public void onTick() {
		if (!Mc.inGame()) {
			return;
		}
		setDisplaySuffix(this.mode.getValue());
		if (!this.mode.is("Gamma")) {
			var player = Mc.player();
			var effect = player.getStatusEffect(StatusEffects.NIGHT_VISION);
			if (effect == null || effect.getDuration() < 200) {
				player.addStatusEffect(new StatusEffectInstance(StatusEffects.NIGHT_VISION, 600, 0, false, false, false));
				this.appliedNightVision = true;
			}
		}
		if (!this.mode.is("Night Vision")) {
			if (this.smoothFade.getValue()) {
				float f = Math.min(1.0f, (System.currentTimeMillis() - this.enableTime) / (float) this.fadeDurationMs.getValue());
				float eased = 1.0f - (1.0f - f) * (1.0f - f);
				float from = this.previousGamma == null ? 0.0f : this.previousGamma.floatValue();
				applyGamma(from + (this.gammaLevel.floatValue() - from) * eased);
			} else {
				applyGamma(this.gammaLevel.floatValue());
			}
		}
	}

	private void applyGamma(float value) {
		try {
			SimpleOption<Double> gamma = Mc.mc().options.getGamma();
			double clamped = Math.max(0.0, Math.min(1.0, value));
			if (!Double.valueOf(clamped).equals(gamma.getValue())) {
				gamma.setValue(clamped);
			}
		} catch (RuntimeException ignored) {
		}
	}
}
