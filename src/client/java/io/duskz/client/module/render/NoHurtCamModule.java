package io.duskz.client.module.render;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;

/** Removes the damage camera tilt (GameRenderer.bobHurt mixin). Ported from Mochi NoHurtCamModule. */
public class NoHurtCamModule extends Module {
	public NoHurtCamModule() {
		super("No Hurt Cam", "Removes the hurt camera tilt.", ModuleCategory.RENDER);
	}
}
