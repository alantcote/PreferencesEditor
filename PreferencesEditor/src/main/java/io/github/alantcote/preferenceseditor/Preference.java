package io.github.alantcote.preferenceseditor;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

/**
 * A preference.
 */
public class Preference {
	/**
	 * The preference definition/value.
	 */
	private StringProperty def;
	
	/**
	 * The preference key.
	 */
	private StringProperty key;

	/**
	 * Construct a new object.
	 * @param key The preference key.
	 * @param def The preference definition/value.
	 */
	public Preference(String key, String def) {
		setKey(key);
		setDef(def);
	}

	/**
	 * Get the preference definition/value property.
	 * @return The preference definition/value property.
	 */
	public StringProperty defProperty() {
		if (def == null)
			def = new SimpleStringProperty(this, "def");
		return def;
	}

	/**
	 * Get the preference definition/value.
	 * @return The preference definition/value.
	 */
	public String getDef() {
		return defProperty().get();
	}

	/**
	 * Get the preference key.
	 * @return The preference key.
	 */
	public String getKey() {
		return keyProperty().get();
	}

	/**
	 * Get the preference key property.
	 * @return The preference key property.
	 */
	public StringProperty keyProperty() {
		if (key == null)
			key = new SimpleStringProperty(this, "key");
		return key;
	}

	/**
	 * Set the preference definition/value.
	 * @param value The new preference definition/value.
	 */
	public void setDef(String value) {
		defProperty().set(value);
	}

	/**
	 * Set the preference key.
	 * @param value The new preference key.
	 */
	public void setKey(String value) {
		keyProperty().set(value);
	}

}
