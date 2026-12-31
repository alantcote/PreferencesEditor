package io.github.alantcote.preferenceseditor;

import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.util.Callback;

/**
 * A factory for preference table cells.
 */
public class PrefTableCellFactory
		implements Callback<TableColumn<Preference, String>,
			TableCell<Preference, String>> {
	
	/**
	 * The string to string converter.
	 */
	protected String2StringConverter converter = new String2StringConverter();
	
	/**
	 * The properties pane controller.
	 */
	protected PropsPaneController propsPaneController;

	/**
	 * Construct a new object.
	 * @param aPropsPaneController The properties pane controller.
	 */
	public PrefTableCellFactory(PropsPaneController aPropsPaneController) {
		propsPaneController = aPropsPaneController;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public TableCell<Preference, String>
			call(TableColumn<Preference, String> arg0) {
		PrefTableCell result =
				new PrefTableCell(propsPaneController, converter);

		return result;
	}

}
