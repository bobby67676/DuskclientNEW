package io.duskz.client.module.misc;

import net.minecraft.util.Identifier;
import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;

/** Renders a custom DuskZ cape on your player (PlayerEntityRenderer mixin). From the reference GUI's Misc column. */
public class CapesModule extends Module {
	public static final Identifier CAPE_TEXTURE = Identifier.of("duskz", "textures/cape.png");

	private final BooleanSetting onlySelf = new BooleanSetting("Only Self", true);

	public CapesModule() {
		super("Capes", "Renders a custom DuskZ cape.", ModuleCategory.MISC);
		addSettings(this.onlySelf);
	}

	public boolean isOnlySelf() {
		return this.onlySelf.getValue();
	}
}
