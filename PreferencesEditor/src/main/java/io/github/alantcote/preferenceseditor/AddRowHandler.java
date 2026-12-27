package io.github.alantcote.preferenceseditor;

import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.control.TableView;

/**
 * A table row handler.
 */
public class AddRowHandler implements EventHandler<ActionEvent> {
	/**
	 * The properties pane controller.
	 */
	protected PropsPaneController propsPaneController;
	
	/**
	 * The table being monitored.
	 */
	protected TableView<Preference> table;

	/**
	 * Construct a new object.
	 * @param aTable The table to monitor.
	 * @param aPropsPaneController The properties pane controller.
	 */
	public AddRowHandler(TableView<Preference> aTable, PropsPaneController aPropsPaneController) {
		table = aTable;
		propsPaneController = aPropsPaneController;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void handle(ActionEvent arg0) {
		ObservableList<Preference> model = table.getItems();
		Preference pref = new Preference("new key", "new def");

		model.add(pref);

		propsPaneController.startEditing();
	}

}
