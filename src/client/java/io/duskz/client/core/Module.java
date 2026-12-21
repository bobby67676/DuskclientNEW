package io.duskz.client.core;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;
import io.duskz.client.core.setting.Setting;

/**
 * Base class for all DuskZ modules. Subclasses register settings in their
 * constructor via {@link #addSettings(Setting...)} and implement behaviour in
 * {@link #onTick()} / {@link #onHudRender(DrawContext, RenderTickCounter)}.
 *
 * Keybinds are stored as GLFW key codes (>= 0), mouse buttons encoded as
 * (-2 - button), and -1 for unbound.
 */
public abstract class Module {
	private final String name;
	private final String description;
	private final ModuleCategory category;
	private final List<Setting> settings = new ArrayList<>();
	private boolean enabled;
	private int bind = -1;
	/** When true, pressing the bind triggers {@link #onActivate()} once instead of toggling. */
	private boolean activation;
	/** When true, the bind is a hold-to-activate key: it never toggles the module;
	 *  {@link #onTick()} also runs while the bind is held. */
	private boolean holdBind;
	/** When true, the bind is a hold-to-activate key: it never toggles the module;
	 *  {@link #onTick()} also runs while the bind is held. */
	private boolean holdBind;
	/** Short value shown next to the module in the ArrayList HUD (e.g. a mode name). */
	private String displaySuffix = "";

	protected Module(String name, String description, ModuleCategory category) {
		this.name = name;
		this.description = description;
		this.category = category;
	}

	protected final <T extends Setting> T addSettings(T... toAdd) {
		for (T s : toAdd) {
			this.settings.add(s);
		}
		return toAdd.length > 0 ? toAdd[0] : null;
	}

	protected final <T extends Setting> T addSetting(T setting) {
		this.settings.add(setting);
		return setting;
	}

	public String getName() {
		return this.name;
	}

	public String getDescription() {
		return this.description;
	}

	public ModuleCategory getCategory() {
		return this.category;
	}

	public List<Setting> getSettings() {
		return this.settings;
	}

	public boolean isEnabled() {
		return this.enabled;
	}

	public int getBind() {
		return this.bind;
	}

	public void setBind(int bind) {
		this.bind = bind;
	}

	public boolean isActivation() {
		return this.activation;
	}

	protected void setActivation(boolean activation) {
		this.activation = activation;
	}

	public boolean isHoldBind() {
		return this.holdBind;
	}

	protected void setHoldBind(boolean holdBind) {
		this.holdBind = holdBind;
	}

	public String getDisplaySuffix() {
		return this.displaySuffix;
	}

	protected void setDisplaySuffix(String suffix) {
		this.displaySuffix = suffix == null ? "" : suffix;
	}

	public final void toggle() {
		setEnabled(!this.enabled);
	}

	public final void setEnabled(boolean value) {
		if (this.enabled == value) {
			return;
		}
		this.enabled = value;
		if (value) {
			onEnable();
		} else {
			onDisable();
		}
		ModuleManager manager = ModuleManager.getInstance();
		if (manager != null && !manager.isLoading()) {
			Notifications.push(this.name, value ? "Enabled" : "Disabled");
			manager.playToggleSound(value);
			ModuleManager.getConfig().markDirty();
		}
	}

	/** Silent state change used while loading the config (no hooks/notifications). */
	final void setEnabledSilently(boolean value) {
		this.enabled = value;
		if (value) {
			onEnable();
		}
	}

	public void onEnable() {
	}

	public void onDisable() {
	}

	/** Called once when an activation module's bind is pressed. */
	public void onActivate() {
	}

	/** Called every client tick while the module is enabled. */
	public void onTick() {
	}

	/** Called every frame while enabled; HUD/visual modules override this. */
	public void onHudRender(DrawContext context, RenderTickCounter tickCounter) {
	}

	/** Number of client ticks since start (monotonic helper for modules). */
	protected static long tickCount() {
		return ModuleManager.getInstance() == null ? 0L : ModuleManager.getInstance().getTickCounter();
	}
}
