package io.duskz.client.core.setting;

/** RGB color setting, edited in the ClickGUI with a hue slider. Stored as 0xRRGGBB. */
public class ColorSetting extends Setting {
	private int rgb;

	public ColorSetting(String name, int defaultRgb) {
		super(name);
		this.rgb = defaultRgb & 0xFFFFFF;
	}

	public int getRgb() {
		return this.rgb;
	}

	/** ARGB color for rendering (with full alpha). */
	public int getColor() {
		return 0xFF000000 | this.rgb;
	}

	public int getColor(int alpha) {
		return (alpha & 0xFF) << 24 | this.rgb;
	}

	public void setRgb(int rgb) {
		this.rgb = rgb & 0xFFFFFF;
	}

	@Override
	public Object serialize() {
		return this.rgb;
	}

	@Override
	public void deserialize(Object value) {
		if (value instanceof Number n) {
			this.rgb = n.intValue() & 0xFFFFFF;
		}
	}
}
