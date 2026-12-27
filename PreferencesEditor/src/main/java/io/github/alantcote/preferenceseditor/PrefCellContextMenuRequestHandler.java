package io.github.alantcote.preferenceseditor;

import java.util.prefs.Preferences;

import javafx.collections.ObservableList;
import javafx.event.EventHandler;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.input.ContextMenuEvent;

/**
 * A handler for context menu requests on tree cells.
 */
public class PrefCellContextMenuRequestHandler implements EventHandler<ContextMenuEvent> {
	/**
	 * The tree cell being monitored.
	 */
	protected PreferencesTreeCell preferencesTreeCell;

	/**
	 * Construct a new object.
	 * @param preferencesTreeCell The tree cell to monitor.
	 */
	public PrefCellContextMenuRequestHandler(PreferencesTreeCell preferencesTreeCell) {
		this.preferencesTreeCell = preferencesTreeCell;
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void handle(ContextMenuEvent event) {
		ContextMenu theMenu = new ContextMenu();
		ObservableList<MenuItem> itemList = theMenu.getItems();
		MenuItem addChildItem = new MenuItem("Add Node");
		MenuItem deletePrefItem = new MenuItem("Delete Node");
		Preferences pref = preferencesTreeCell.getItem();

		if (null != pref) {
			double x = event.getScreenX();
			double y = event.getScreenY();

			addChildItem.setOnAction(new AddNodeHandler(preferencesTreeCell));
			deletePrefItem.setOnAction(new DeleteNodeHandler(preferencesTreeCell));

			itemList.add(addChildItem);
			itemList.add(deletePrefItem);

			theMenu.show(preferencesTreeCell, x, y);
		}
	}

}
