package io.duskz.client.core.setting;

public class NumberSetting extends Setting {
	private double value;
	private final double min;
	private final double max;
	private final double step;

	public NumberSetting(String name, double min, double max, double defaultValue, double step) {
		super(name);
		this.min = min;
		this.max = max;
		this.step = step;
		this.value = clamp(defaultValue);
	}

	public double getValue() {
		return this.value;
	}

	public float floatValue() {
		return (float) this.value;
	}

	public int intValue() {
		return (int) Math.round(this.value);
	}

	public double getMin() {
		return this.min;
	}

	public double getMax() {
		return this.max;
	}

	public double getStep() {
		return this.step;
	}

	public double clamp(double v) {
		return Math.max(this.min, Math.min(this.max, v));
	}

	public void setValue(double v) {
		this.value = clamp(v);
	}

	/** 0..1 position of the current value between min and max (for sliders). */
	public double getNormalized() {
		if (this.max <= this.min) {
			return 0.0;
		}
		return (this.value - this.min) / (this.max - this.min);
	}

	public void setNormalized(double n) {
		setValue(this.min + n * (this.max - this.min));
	}

	@Override
	public Object serialize() {
		return this.value;
	}

	@Override
	public void deserialize(Object value) {
		if (value instanceof Number n) {
			this.value = clamp(n.doubleValue());
		}
	}
}
