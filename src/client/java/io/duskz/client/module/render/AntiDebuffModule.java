package io.duskz.client.module.render;

import net.minecraft.entity.effect.StatusEffects;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;
import io.duskz.client.util.Mc;

/** Removes blindness/darkness/nausea visuals client-side. Ported from Mochi AntiDebuffModule. */
public class AntiDebuffModule extends Module {
	private final BooleanSetting blindness = new BooleanSetting("Blindness", true);
	private final BooleanSetting darkness = new BooleanSetting("Darkness", true);
	private final BooleanSetting nausea = new BooleanSetting("Nausea", true);

	public AntiDebuffModule() {
		super("Anti Debuff", "Removes blindness darkness and nausea visuals.", ModuleCategory.RENDER);
		addSettings(this.blindness, this.darkness, this.nausea);
	}

	@Override
	public void onTick() {
		var player = Mc.player();
		if (player == null) {
			return;
		}
		if (this.blindness.getValue() && player.getStatusEffect(StatusEffects.BLINDNESS) != null) {
			player.removeStatusEffect(StatusEffects.BLINDNESS);
		}
		if (this.darkness.getValue() && player.getStatusEffect(StatusEffects.DARKNESS) != null) {
			player.removeStatusEffect(StatusEffects.DARKNESS);
		}
		if (this.nausea.getValue() && player.getStatusEffect(StatusEffects.NAUSEA) != null) {
			player.removeStatusEffect(StatusEffects.NAUSEA);
		}
	}
}
