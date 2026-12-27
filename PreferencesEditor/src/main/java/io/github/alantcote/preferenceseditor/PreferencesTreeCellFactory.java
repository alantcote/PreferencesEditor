package io.github.alantcote.preferenceseditor;

import java.util.prefs.Preferences;

import javafx.event.EventHandler;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeView;
import javafx.scene.input.MouseEvent;
import javafx.util.Callback;

/**
 * A factory for PreferencesTreeCell objects.
 */
public class PreferencesTreeCellFactory implements Callback<TreeView<Preferences>, TreeCell<Preferences>> {

	/**
	 * Construct a new object.
	 */
	public PreferencesTreeCellFactory() {
		super();
	}

	/**
	 * {@inheritDoc}
	 */
	@Override
	public TreeCell<Preferences> call(TreeView<Preferences> param) {
		final TreeCell<Preferences> tc = new PreferencesTreeCell();

		tc.addEventHandler(MouseEvent.MOUSE_CLICKED, new EventHandler<MouseEvent>() {

			@Override
			public void handle(MouseEvent event) {
				if (event.getClickCount() > 1) {
					tc.startEdit();
				}
			}

		});

		return tc;
	}

}
