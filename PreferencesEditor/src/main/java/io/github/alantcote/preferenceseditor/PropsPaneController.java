package io.github.alantcote.preferenceseditor;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.beans.property.SimpleObjectProperty;
import javafx.beans.value.ObservableValue;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableColumn.CellDataFeatures;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.KeyEvent;
import javafx.util.Callback;

/**
 * A controller for the properties pane.
 */
public class PropsPaneController {
	/**
	 * Apply button in the properties pane.
	 */
	protected Button applyButton;

	/**
	 * Cancel button in the properties pane.
	 */
	protected Button cancelButton;

	/**
	 * Properties table Def column in the properties table.
	 */
	protected TableColumn<Preference, String> defColumn;

	/**
	 * The state of editing vs. not editing.
	 */
	protected boolean editing = false;

	/**
	 * Error message Label.
	 */
	protected Label errMssgLabel;

	/**
	 * Properties table Key column.
	 */
	protected TableColumn<Preference, String> keyColumn;

	/**
	 * TextField in the properties pane.
	 */
	protected TextField nodeNameTextField;

	/**
	 * The list of preferences.
	 */
	protected List<Preference> preferenceList = new ArrayList<Preference>();

	/**
	 * The observable list of preferences.
	 */
	protected ObservableList<Preference> preferenceMembers = FXCollections.observableArrayList(preferenceList);

	/**
	 * The item whose properties are being considered.
	 */
	protected SimpleObjectProperty<Preferences> preferencesProperty = new SimpleObjectProperty<>();
	
	/**
	 * Properties table in the properties pane.
	 */
	protected TableView<Preference> prefsTable;

	/**
	 * Construct a new object.
	 * @param defColumn The definition column in the table.
	 * @param errMssgLabel A label to contain error messages.
	 * @param keyColumn The key column in the table.
	 * @param aNodeNameTextField The node name text field.
	 * @param prefsPaneTable The table.
	 * @param propsPaneApplyButton The Apply button.
	 * @param propsPaneCancelButton The Cancel button.
	 * @param propsPaneNameField The name field.
	 */
	public PropsPaneController(TableColumn<Preference, String> defColumn, Label errMssgLabel,
			TableColumn<Preference, String> keyColumn, TextField aNodeNameTextField,
			TableView<Preference> prefsPaneTable, Button propsPaneApplyButton, Button propsPaneCancelButton,
			TextField propsPaneNameField) {
		this.defColumn = defColumn;
		this.errMssgLabel = errMssgLabel;
		this.keyColumn = keyColumn;
		nodeNameTextField = aNodeNameTextField;
		prefsTable = prefsPaneTable;
		applyButton = propsPaneApplyButton;
		cancelButton = propsPaneCancelButton;

		prefsTable.setItems(preferenceMembers);
		keyColumn.setCellFactory(new PrefTableCellFactory(this));
		keyColumn.setCellValueFactory(new Callback<CellDataFeatures<Preference, String>, ObservableValue<String>>() {
			public ObservableValue<String> call(CellDataFeatures<Preference, String> p) {
				// p.getValue() returns the Key value for a particular TableView row
				return p.getValue().getKeyProperty();
			}
		});
		defColumn.setCellFactory(new PrefTableCellFactory(this));
		defColumn.setCellValueFactory(new Callback<CellDataFeatures<Preference, String>, ObservableValue<String>>() {
			public ObservableValue<String> call(CellDataFeatures<Preference, String> p) {
				// p.getValue() returns the Def value for a particular TableView row
				return p.getValue().getDefProperty();
			}
		});
		prefsTable.setOnContextMenuRequested(new PrefTableContextMenuRequestHandler(prefsTable, this));

		applyButton.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				if (editing) {
					commitEditing();
				}
			}

		});

		cancelButton.setOnAction(new EventHandler<ActionEvent>() {

			@Override
			public void handle(ActionEvent arg0) {
				if (editing) {
					cancelEditing();
				}
			}

		});

		nodeNameTextField.addEventHandler(KeyEvent.KEY_TYPED, new EventHandler<KeyEvent>() {

			@Override
			public void handle(KeyEvent arg0) {
				startEditing();
			}

		});
	}

	/**
	 * Get the preferences property.
	 * @return The preferences property.
	 */
	public ReadOnlyObjectProperty<Preferences> getPreferencesProperty() {
		return preferencesProperty;
	}

	/**
	 * Set the preferences item.
	 * @param prefsItem The preferences item.
	 */
	public void setPreferences(Preferences prefsItem) {
		setPreferencesProp(prefsItem);

		cancelEditing();
	}

	/**
	 * Cancel the changes, if any.
	 */
	protected void cancelEditing() {
		Preferences prefsItem = getPreferences();

		if ((prefsItem == null) || (prefsItem.parent() == null)) {
			nodeNameTextField.setEditable(false);
			prefsTable.setEditable(false);
		} else {
			nodeNameTextField.setEditable(true);
			prefsTable.setEditable(true);
		}

		applyButton.setDisable(true);
		cancelButton.setDisable(true);

		setNameFieldContent(prefsItem);
		setTableContent(prefsItem);
	}

	/**
	 * Write the content as edited to the preference item.
	 */
	protected void commitEditing() {
		errMssgLabel.setText("");

		if (isDisplayedContentValid()) {
			if (doCommit()) {
				setEditing(false);
			}
		}

	}

	/**
	 * Commit the edited material to the preferences node.
	 * @return True if the commit succeeds. 
	 */
	protected boolean doCommit() {
		ArrayList<Preference> prefItems = new ArrayList<>(preferenceMembers);
		Preferences prefs = preferencesProperty.get();
		String oldName = prefs.name();
		String newName = nodeNameTextField.getText();

		if (errMssgLabel.getText().length() > 0) {
			return false;
		}

		// if the name has changed, make a new node for the content
		if (!oldName.equals(newName)) {
			Preferences parentPrefs = prefs.parent();
			Preferences newPrefs = parentPrefs.node(newName);

			try {
				prefs.removeNode();
			} catch (BackingStoreException e) {
				e.printStackTrace();

				errMssgLabel.setText("Caught exception: " + e.getLocalizedMessage() + " No harm done.");

				return false;
			}

			prefs = newPrefs;
		}

		try {
			prefs.clear();

			for (Preference aPref : prefItems) {
				prefs.put(aPref.getKey(), aPref.getDef());
			}

			prefs.sync();
		} catch (BackingStoreException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		setPreferences(prefs);

		return true;
	}

	/**
	 * Get the preferences.
	 * @return The preferences.
	 */
	protected Preferences getPreferences() {
		return preferencesProperty.get();
	}

	/**
	 * Determine whether the displayed content passes validity checks.
	 * @return True if the content passes.
	 */
	protected boolean isDisplayedContentValid() {
		if (!isDisplayedNameValid()) {
			return false;
		}

		return isDisplayedTableContentValid();
	}

	// return true if nodeNameTextField passes validity checks

	/**
	 * Determine whether the displayed name passes validity checks.
	 * @return True if the name passes.
	 */
	protected boolean isDisplayedNameValid() {
		Preferences prefsItem = getPreferences();
		String oldName = prefsItem.name();
		String newName = nodeNameTextField.getText();

		if (!oldName.equals(newName)) {
			if (-1 < newName.indexOf('/')) {
				errMssgLabel.setText("Name cannot contain '/' characters.");

				return false;
			} else if (newName.length() < 1) {
				errMssgLabel.setText("Name cannot be \\\"\\\".");

				return false;
			} else {
				// new name is different from the old one
				// check whether there will be a name collision
				Preferences parentPrefs = prefsItem.parent();
				String parentPath = parentPrefs.absolutePath();
				String proposedPath = parentPath + "/" + newName;
				boolean isCollision;

				try {
					isCollision = prefsItem.nodeExists(proposedPath);
				} catch (BackingStoreException e) {
					e.printStackTrace();

					errMssgLabel.setText("Caught exception: " + e.getLocalizedMessage() + " No harm done.");

					return false;
				}

				if (isCollision) {
					errMssgLabel.setText("Name is already in use.");

					return false;
				}
			}
		}

		return true;
	}

	/**
	 * Determine whether the displayed table content passes validity checks.
	 * @return True if the content passes.
	 */
	protected boolean isDisplayedTableContentValid() {
		HashSet<String> keySet = new HashSet<>();

		for (Preference pref : preferenceMembers) {
			String key = pref.getKey();
			String def = pref.getDef();

			if (key.length() > Preferences.MAX_KEY_LENGTH) {
				errMssgLabel.setText("Key cannot contain more than " + Preferences.MAX_KEY_LENGTH + " characters.");

				return false;
			}

			if (def.length() > Preferences.MAX_VALUE_LENGTH) {
				errMssgLabel.setText("Def cannot contain more than " + Preferences.MAX_VALUE_LENGTH + " characters.");

				return false;
			}

			if (keySet.contains(key)) {
				errMssgLabel.setText("More than one preference with the same Key.");

				return false;
			}

			keySet.add(key);
		}

		return true;
	}

	/**
	 * Set the editing status.
	 * @param editing The editing state.
	 */
	protected void setEditing(boolean editing) {
		this.editing = editing;

		applyButton.setDisable(!editing);
		cancelButton.setDisable(!editing);
	}

	/**
	 * Set the name field content.
	 * @param preferencesItem The source of the name field content to use.
	 */
	protected void setNameFieldContent(Preferences preferencesItem) {
		nodeNameTextField.setText(PreferencesTreeCell.textForPref(preferencesItem));
	}

	/**
	 * Set the preferences property.
	 * @param prefs The new property.
	 */
	protected void setPreferencesProp(Preferences prefs) {
		preferencesProperty.set(prefs);
	}

	/**
	 * Set the table content as given by a preferences node.
	 * @param prefsItem The preferences node.
	 */
	protected void setTableContent(Preferences prefsItem) {
		preferenceMembers.clear();

		if (prefsItem != null) {
			try {
				String[] keys = prefsItem.keys();

				for (String key : keys) {
					String def = prefsItem.get(key, "<undefined>");

					preferenceMembers.add(new Preference(key, def));
				}
			} catch (BackingStoreException e) {
				errMssgLabel.setText(e.getLocalizedMessage());
				e.printStackTrace();
			}
		}
	}

	/**
	 * Start editing.
	 */
	protected void startEditing() {
		setEditing(true);
	}

}
