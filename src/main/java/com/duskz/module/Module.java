package com.duskz.module;

/** Base class of everything that can be toggled from the click GUI. */
public abstract class Module {
	private final String name;
	private final String description;
	private boolean enabled;

	protected Module(String name, String description) {
		this.name = name;
		this.description = description;
	}

	public final String getName() {
		return this.name;
	}

	public final String getDescription() {
		return this.description;
	}

	public final boolean isEnabled() {
		return this.enabled;
	}

	public final void setEnabled(boolean enabled) {
		if (this.enabled == enabled) {
			return;
		}

		this.enabled = enabled;

		if (enabled) {
			this.onEnable();
		} else {
			this.onDisable();
		}
	}

	public final void toggle() {
		this.setEnabled(!this.enabled);
	}

	protected void onEnable() {
	}

	protected void onDisable() {
	}

	/** Called once per client tick while the module is enabled. */
	public void tick() {
	}
}
