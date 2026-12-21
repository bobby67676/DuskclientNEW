package io.duskz.client.module.render;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.setting.BooleanSetting;

/**
 * Hides selected visual overlays. From the reference GUI's Render column.
 * Fire/portal overlays are cancelled by mixins (require=0, no crash if changed).
 */
public class NoRenderModule extends Module {
	private final BooleanSetting fireOverlay = new BooleanSetting("Fire Overlay", true);
	private final BooleanSetting hurtCam = new BooleanSetting("Hurt Cam", false);
	private final BooleanSetting portalOverlay = new BooleanSetting("Portal Overlay", false);

	public NoRenderModule() {
		super("No Render", "Hides fire, hurt-cam and portal overlays.", ModuleCategory.RENDER);
		addSettings(this.fireOverlay, this.hurtCam, this.portalOverlay);
	}

	public boolean isFireEnabled() {
		return isEnabled() && this.fireOverlay.getValue();
	}

	public boolean isHurtCamEnabled() {
		return isEnabled() && this.hurtCam.getValue();
	}

	public boolean isPortalEnabled() {
		return isEnabled() && this.portalOverlay.getValue();
	}
}
