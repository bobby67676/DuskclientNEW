package io.duskz.client.core.setting;

public class BooleanSetting extends Setting {
	private boolean value;

	public BooleanSetting(String name, boolean defaultValue) {
		super(name);
		this.value = defaultValue;
	}

	public boolean getValue() {
		return this.value;
	}

	public void setValue(boolean value) {
		this.value = value;
	}

	public void toggle() {
		this.value = !this.value;
	}

	@Override
	public Object serialize() {
		return this.value;
	}

	@Override
	public void deserialize(Object value) {
		if (value instanceof Boolean b) {
			this.value = b;
		}
	}
}
