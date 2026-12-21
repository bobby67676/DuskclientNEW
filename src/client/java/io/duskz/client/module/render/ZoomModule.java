package io.duskz.client.module.render;

import io.duskz.client.core.Module;
import io.duskz.client.core.ModuleCategory;
import io.duskz.client.core.ModuleManager;
import io.duskz.client.core.setting.NumberSetting;
import io.duskz.client.util.Mc;

/** Hold the zoom bind to telescope (FOV divided by the zoom factor). Ported from Anubis ZoomModule. */
public class ZoomModule extends Module {
	private final NumberSetting zoomFactor = new NumberSetting("Zoom Factor", 1.5, 12.0, 4.0, 0.1);
	private final NumberSetting smoothSpeed = new NumberSetting("Smooth Speed", 0.1, 1.0, 0.35, 0.05);

	private Integer baseFov;
	private boolean zooming;

	public ZoomModule() {
		super("Zoom", "Hold the bind to zoom in.", ModuleCategory.RENDER);
		setHoldBind(true);
		addSettings(this.zoomFactor, this.smoothSpeed);
	}

	@Override
	public void onTick() {
		if (Mc.mc() == null || Mc.mc().options == null) {
			return;
		}
		if (this.baseFov == null) {
			try {
				this.baseFov = Mc.mc().options.getFov().getValue();
			} catch (RuntimeException ignored) {
				return;
			}
		}
		boolean want = ModuleManager.isBindDown(getBind());
		int target = want ? Math.max(10, (int) (this.baseFov / this.zoomFactor.getValue())) : this.baseFov;
		try {
			int current = Mc.mc().options.getFov().getValue();
			if (current != target) {
				double k = this.smoothSpeed.getValue();
				int next = (int) Math.round(current + (target - current) * k);
				if (next == current) {
					next = target;
				}
				Mc.mc().options.getFov().setValue(next);
			}
			this.zooming = want;
		} catch (RuntimeException ignored) {
		}
	}

	@Override
	public void onDisable() {
		if (this.baseFov != null && Mc.mc() != null && Mc.mc().options != null) {
			try {
				Mc.mc().options.getFov().setValue(this.baseFov);
			} catch (RuntimeException ignored) {
			}
		}
		this.zooming = false;
	}
}
