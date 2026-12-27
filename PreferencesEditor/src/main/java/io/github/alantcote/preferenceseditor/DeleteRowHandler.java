package io.github.alantcote.preferenceseditor;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TableView;

/**
 * A handler for row deletion events.
 */
public class DeleteRowHandler implements EventHandler<ActionEvent> {
	/**
	 * The table cell being monitored.
	 */
	protected PrefTableCell prefTableCell;
	
	/**
	 * The property details pane controller.
	 */
	protected PropsPaneController propsPaneController;

	/**
	 * Construct a new object.
	 * @param aPrefTableCell The table cell to monitor.
	 * @param aPropsPaneController The property details pane controller.
	 */
	public DeleteRowHandler(PrefTableCell aPrefTableCell, PropsPaneController aPropsPaneController) {
		prefTableCell = aPrefTableCell;
		propsPaneController = aPropsPaneController;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void handle(ActionEvent arg0) {
		TableView<Preference> table = prefTableCell.getTableView();
		ObservableList<Preference> model = table.getItems();
		int rowIndex = prefTableCell.getIndex();

		if (model.size() > rowIndex) {
			model.remove(rowIndex);

			propsPaneController.startEditing();
		}
	}

}
