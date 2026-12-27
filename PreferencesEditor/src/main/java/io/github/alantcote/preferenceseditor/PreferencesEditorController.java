package io.github.alantcote.preferenceseditor;

import java.net.URL;
import java.util.ResourceBundle;
import java.util.prefs.Preferences;

import javafx.application.HostServices;
import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.MenuItem;
import javafx.scene.control.MultipleSelectionModel;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeView;
import javafx.scene.layout.BorderPane;

/**
 * Constructed by the FXML loader, this object wraps the scene graph.
 */
public class PreferencesEditorController {
	/**
	 * The name of the "Help/About" resource.
	 */
	public static final String HELP_ABOUT_RESOURCE = "helpAbout.html";
	
	/**
	 * The URL to the "Help/Usage" material.
	 */
	public static final String HELP_USAGE_URL = "https://github.com/alantcote/PreferencesEditor/wiki/Usage";

	/**
	 * The browser launcher.
	 */
	protected PopupBrowserLauncher browserLauncher = null;

	/**
	 * Def column in the properties table.
	 */
	@FXML
	protected TableColumn<Preference, String> defColumn;

	/**
	 * Error message Label.
	 */
	@FXML
	protected Label errMssgLabel;

	/**
	 * File/Exit menu item.
	 */
	@FXML
	protected MenuItem fileExitMenuItem;

	/**
	 * Help/About menu item.
	 */
	@FXML
	protected MenuItem helpAboutMenuItem;

	/**
	 * Help/Usage menu item.
	 */
	@FXML
	protected MenuItem helpUsageMenuItem;

	/**
	 * The host services.
	 */
	protected HostServices hostServices = null;

	/**
	 * Properties table Key column in the properties table.
	 */
	@FXML
	protected TableColumn<Preference, String> keyColumn;

	/**
	 * URL location of the FXML file that was given to the FXMLLoader.
	 */
	@FXML
	protected URL location;

	/**
	 * TextField in the properties pane.
	 */
	@FXML
	protected TextField nodeNameTextField;

	/**
	 * Properties table in the properties pane.
	 */
	@FXML
	protected TableView<Preference> prefsPaneTable;

	/**
	 * TreeView for preferences.
	 */
	@FXML
	protected TreeView<Preferences> prefsTreeView;

	/**
	 * Cancel button in the properties pane.
	 */
	@FXML
	protected Button propsPaneApplyButton;

	/**
	 * Cancel button in the properties pane.
	 */
	@FXML
	protected Button propsPaneCancelButton;

	/**
	 * Properties pane controller.
	 */
	protected PropsPaneController propsPaneController;

	/**
	 * Name field in the properties pane.
	 */
	@FXML
	protected TextField propsPaneNameField;

	/**
	 * ResourceBundle that was given to the FXMLLoader.
	 */
	@FXML
	protected ResourceBundle resources;

	/**
	 * Root pane.
	 */
	@FXML
	protected BorderPane rootPane;

	/**
	 * Construct a new object.
	 */
	public PreferencesEditorController() {
		super();
	}

	/**
	 * Called by the FXML loader after the FXML scene graph info has been
	 * loaded, this method applies needed tweaks to the scene graph.
	 */
	@FXML
	protected void initialize() {

		fileExitMenuItem.setOnAction(new EventHandler<ActionEvent>() {

			/**
			 * {@inheritDoc}
			 */
			@Override
			public void handle(ActionEvent arg0) {
				System.exit(0);
			}

		});

		helpUsageMenuItem.setOnAction(new EventHandler<ActionEvent>() {

			/**
			 * {@inheritDoc}
			 */
			@Override
			public void handle(ActionEvent arg0) {
				setupBrowserLauncher();

				browserLauncher.popup(HELP_USAGE_URL);
			}

		});

		helpAboutMenuItem.setOnAction(new EventHandler<ActionEvent>() {

			/**
			 * {@inheritDoc}
			 */
			@Override
			public void handle(ActionEvent arg0) {
				URL url = getClass().getResource(HELP_ABOUT_RESOURCE);

				if (url != null) {
					setupBrowserLauncher();

					browserLauncher.openWebViewDialog(url.toExternalForm(), 300, 400);
				}
			}

		});

		inizPrefsTreeView();
		inizPropsPane();

		// set up the wiring
		wirePropsPaneToPrefsTreeView();

		prefsTreeView.getSelectionModel().selectIndices(0);
	}

	/**
	 * Initialize the tree view.
	 */
	protected void inizPrefsTreeView() {
		PreferencesTreeItem rootTreeItem = new PreferencesTreeItem(null);

		prefsTreeView.setCellFactory(new PreferencesTreeCellFactory());
		prefsTreeView.setRoot(rootTreeItem);
		prefsTreeView.refresh();
	}

	/**
	 * Initialize the property details pane.
	 */
	protected void inizPropsPane() {

		propsPaneController = new PropsPaneController(defColumn, errMssgLabel, keyColumn, nodeNameTextField,
				prefsPaneTable, propsPaneApplyButton, propsPaneCancelButton, propsPaneNameField);
	}

	/**
	 * Set up the browser launcher.
	 */
	protected void setupBrowserLauncher() {
		if (browserLauncher == null) {
			Object userObject = rootPane.getUserData();

			if (userObject instanceof HostServices) {
				hostServices = (HostServices) userObject;
			}

			browserLauncher = new PopupBrowserLauncher(hostServices);
		}
	}

	/**
	 * Connect the property details pane to the properties tree view.
	 */
	protected void wirePropsPaneToPrefsTreeView() {
		MultipleSelectionModel<TreeItem<Preferences>> treeSelModel = prefsTreeView.getSelectionModel();
		ObservableList<? extends Integer> prefsTreeViewSelectIndices = treeSelModel.getSelectedIndices();

		propsPaneController.setPreferences(null);

		prefsTreeViewSelectIndices.addListener(new ListChangeListener<Integer>() {

			/**
			 * {@inheritDoc}
			 */
			@Override
			public void onChanged(Change<? extends Integer> arg0) {
//				System.out.println("prefsTreeView selection change: arg0 = " + arg0);

				ObservableList<? extends Integer> prefsTreeViewSelectIndices = arg0.getList();

				if (!prefsTreeViewSelectIndices.isEmpty()) {
					int selIndex = prefsTreeViewSelectIndices.get(0);

//					System.out.println("prefsTreeView selection change: selIndex = " + selIndex);

					// tell the props pane about the change
					propsPaneController.setPreferences(prefsTreeView.getTreeItem(selIndex).getValue());
				}
			}

		});

	}

}
