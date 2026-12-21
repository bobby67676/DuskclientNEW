package io.duskz.client.core;

/**
 * Module categories, in the exact order used by the DuskZ ClickGUI
 * (Combat / Render / Player / Movement / Misc, matching the reference GUI).
 */
public enum ModuleCategory {
	COMBAT("Combat"),
	RENDER("Render"),
	PLAYER("Player"),
	MOVEMENT("Movement"),
	MISC("Misc");

	private final String name;

	ModuleCategory(String name) {
		this.name = name;
	}

	public String getDisplayName() {
		return this.name;
	}
}
