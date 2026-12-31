package io.github.alantcote.preferenceseditor;

import javafx.scene.control.cell.TextFieldTableCell;

/**
 * A table cell for the preference details pane.
 */
public class PrefTableCell extends TextFieldTableCell<Preference, String> {
	/**
	 * The properties detail pane controller.
	 */
	protected PropsPaneController propsPaneController;

	/**
	 * Construct a new object.
	 * @param aPropsPaneController The properties detail pane controller.
	 * @param aConverter A string to string converter.
	 */
	public PrefTableCell(PropsPaneController aPropsPaneController,
			String2StringConverter aConverter) {
		super(aConverter);

		propsPaneController = aPropsPaneController;

		setOnContextMenuRequested(new PrefTableCellContextMenuRequestHandler(
				this, propsPaneController));
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void startEdit() {
		super.startEdit();

		propsPaneController.startEditing();
	}

}
