package io.duskz.client.core.setting;

public class ModeSetting extends Setting {
	private final String[] options;
	private int index;

	public ModeSetting(String name, String defaultOption, String... options) {
		super(name);
		this.options = options.length > 0 ? options : new String[] {defaultOption};
		this.index = 0;
		for (int i = 0; i < this.options.length; i++) {
			if (this.options[i].equals(defaultOption)) {
				this.index = i;
				break;
			}
		}
	}

	public String getValue() {
		return this.options[this.index];
	}

	public int getIndex() {
		return this.index;
	}

	public String[] getOptions() {
		return this.options;
	}

	public void setIndex(int index) {
		if (index >= 0 && index < this.options.length) {
			this.index = index;
		}
	}

	public void cycle(int direction) {
		this.index = Math.floorMod(this.index + direction, this.options.length);
	}

	public boolean is(String option) {
		return getValue().equals(option);
	}

	@Override
	public Object serialize() {
		return this.index;
	}

	@Override
	public void deserialize(Object value) {
		if (value instanceof Number n) {
			setIndex(n.intValue());
		} else if (value instanceof String s) {
			for (int i = 0; i < this.options.length; i++) {
				if (this.options[i].equals(s)) {
					this.index = i;
					break;
				}
			}
		}
	}
}
