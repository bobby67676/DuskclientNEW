package io.duskz.client.core.setting;

/** Base class for module settings. Settings are persisted by name in the config file. */
public abstract class Setting {
	private final String name;

	protected Setting(String name) {
		this.name = name;
	}

	public String getName() {
		return this.name;
	}

	/** JSON-serializable value representation used by ConfigManager. */
	public abstract Object serialize();

	public abstract void deserialize(Object value);
}
