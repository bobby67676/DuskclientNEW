package com.duskz.module;

import com.duskz.DuskZClient;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.OptionInstance;

/**
 * Hold the zoom key to zoom in. The zoom is applied to the game's own field of view
 * option, so it needs no mixins and always works in the normal game.
 */
public class ZoomModule extends Module {
	private static final float TARGET = 0.32F;

	private int savedFov = -1;
	private float current = 1.0F;

	public ZoomModule() {
		super("Zoom", "Hold the zoom key (C by default) to zoom the camera");
	}

	@Override
	public void tick() {
		KeyMapping key = DuskZClient.getZoomKey();
		this.applyZoom(key != null && key.isDown());
	}

	/**
	 * Applies (or releases) the zoom. Called every tick with the state of the zoom key.
	 */
	public void applyZoom(boolean zooming) {
		Minecraft minecraft = Minecraft.getInstance();
		OptionInstance<Integer> fov = minecraft.options.fov();

		if (zooming) {
			if (this.savedFov < 0) {
				this.savedFov = fov.get();
			}

			this.current += (TARGET - this.current) * 0.5F;

			if (this.current - TARGET < 0.02F) {
				this.current = TARGET;
			}

			fov.set(Math.max(1, Math.round(this.savedFov * this.current)));
		} else if (this.savedFov >= 0) {
			fov.set(this.savedFov);
			this.savedFov = -1;
			this.current = 1.0F;
		}
	}

	@Override
	protected void onDisable() {
		if (this.savedFov >= 0) {
			Minecraft.getInstance().options.fov().set(this.savedFov);
			this.savedFov = -1;
			this.current = 1.0F;
		}
	}
}
