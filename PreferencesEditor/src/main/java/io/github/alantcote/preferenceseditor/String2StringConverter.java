package io.github.alantcote.preferenceseditor;

import javafx.util.StringConverter;

/**
 * A specialization of StringConverter that converts strings to strings.
 */
public class String2StringConverter extends StringConverter<String> {

	/**
	 * Construct a new object.
	 */
	public String2StringConverter() {
		super();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String fromString(String arg0) {
		return arg0;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public String toString(String arg0) {
		return arg0;
	}

}
