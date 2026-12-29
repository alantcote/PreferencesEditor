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
	protected StringProperty def;
	
	/**
	 * The preference key.
	 */
	protected StringProperty key;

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
	 * Get the def value.
	 * @return The preference definition/value.
	 */
	public String getDef() {
		return getDefProperty().get();
	}

	/**
	 * Get the def property.
	 * @return The def property.
	 */
	public StringProperty getDefProperty() {
		if (def == null)
			def = new SimpleStringProperty(this, "def");
		return def;
	}

	/**
	 * Get the key value.
	 * @return The preference key.
	 */
	public String getKey() {
		return getKeyProperty().get();
	}

	/**
	 * Get the key property.
	 * @return The key property.
	 */
	public StringProperty getKeyProperty() {
		if (key == null)
			key = new SimpleStringProperty(this, "key");
		return key;
	}

	/**
	 * Set the preference definition/value.
	 * @param value The new preference definition/value.
	 */
	public void setDef(String value) {
		getDefProperty().set(value);
	}

	/**
	 * Set the preference key.
	 * @param value The new preference key.
	 */
	public void setKey(String value) {
		getKeyProperty().set(value);
	}

}
