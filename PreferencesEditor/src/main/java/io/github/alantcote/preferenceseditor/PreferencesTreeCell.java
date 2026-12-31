package io.github.alantcote.preferenceseditor;

import java.util.prefs.Preferences;

import javafx.beans.property.ObjectProperty;
import javafx.event.EventHandler;
import javafx.scene.control.Tooltip;
import javafx.scene.control.TreeCell;
import javafx.scene.input.ContextMenuEvent;

/**
 * A tree cell for the preferences tree view.
 */
public class PreferencesTreeCell extends TreeCell<Preferences> {
	/**
	 * Get the string value of a preferences node.
	 * @param pref The preferences node.
	 * @return The string value.
	 */
	public static String textForPref(Preferences pref) {
		String tfp;

		if (pref == null) {
			tfp = "Preferences";
		} else {
			try {
				if (pref.parent() == null) {
					tfp = pref.toString();
				} else {
					tfp = pref.name();
				}
			} catch (IllegalStateException e) {
				tfp = e.getLocalizedMessage();
			}
		}

		return tfp;
	}
	
	/**
	 * Construct a new object.
	 */
	public PreferencesTreeCell() {
		super();

		ObjectProperty<EventHandler<? super ContextMenuEvent>> ocmr =
				onContextMenuRequestedProperty();

		ocmr.setValue(new PrefCellContextMenuRequestHandler(this));
	}

	/**
	 * Update the item.
	 * @param item The preferences node.
	 * @param empty Indicates that the node doesn't contain useful info.
	 */
	protected void updateItem(Preferences item, boolean empty) {

		super.updateItem(item, empty);

		if (empty) {
			setText(null);
			setGraphic(null);
		} else {
			String tfp = textForPref(item);

			setText(textForPref(item));
			setTooltip(new Tooltip(tfp));
		}
	}
}
