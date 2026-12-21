package io.duskz.client.core.setting;

public class StringSetting extends Setting {
	private String value;

	public StringSetting(String name, String defaultValue) {
		super(name);
		this.value = defaultValue == null ? "" : defaultValue;
	}

	public String getValue() {
		return this.value;
	}

	public void setValue(String value) {
		this.value = value == null ? "" : value;
	}

	@Override
	public Object serialize() {
		return this.value;
	}

	@Override
	public void deserialize(Object value) {
		if (value instanceof String s) {
			this.value = s;
		}
	}
}
