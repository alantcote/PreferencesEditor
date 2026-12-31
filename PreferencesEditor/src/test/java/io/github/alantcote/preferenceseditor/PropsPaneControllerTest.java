/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.prefs.BackingStoreException;
import java.util.prefs.Preferences;

import org.jmock.Mockery;
import org.jmock.imposters.ByteBuddyClassImposteriser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.beans.property.ReadOnlyObjectProperty;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class)
class PropsPaneControllerTest {
	private static final String CHILDPREFERENCESNAME = "childPreferences";
	Mockery context = new Mockery() {{
        setImposteriser(ByteBuddyClassImposteriser.INSTANCE);
    }};

    /**
     * Will be called with {@code @Before} semantics, i. e. before each test method.
     *
     * @param stage - Will be injected by the test runner.
     */
    @Start
    private void start(Stage stage) {
        stage.setScene(new Scene(new StackPane(new Button()), 100, 100));
        
        stage.show();
    }

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#cancelEditing()}.
	 */
	@Test
	void testCancelEditing() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.startEditing();
		fixture.cancelEditing();
		
		assertTrue(concretePropsPaneApplyButton.isDisable());
		assertTrue(concretePropsPaneCancelButton.isDisable());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#commitEditing()}.
	 */
	@Test
	void testCommitEditing() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setPreferences(concretePreferences);
		
		concreteANodeNameTextField.setText(concretePreferences.toString());
		
		fixture.startEditing();
		
		fixture.commitEditing();
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#doCommit()}.
	 * @throws BackingStoreException 
	 */
	@Test
	void testDoCommit() throws BackingStoreException {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		concretePreferences.flush();
		concretePreferences.sync();
		
		fixture.setPreferences(childPreferences);
		
		concreteANodeNameTextField.setText(childPreferences.toString());
		
		fixture.startEditing();
		
		assertTrue(fixture.doCommit());
		
//		// clean up from the test 
//		childPreferences.removeNode();
//		concretePreferences.flush();
//		concretePreferences.sync();
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#getPreferences()}.
	 */
	@Test
	void testGetPreferences() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setPreferences(concretePreferences);
		
		assertEquals(concretePreferences, fixture.getPreferences());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#getPreferencesProperty()}.
	 */
	@Test
	void testGetPreferencesProperty() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		ReadOnlyObjectProperty<Preferences> response =
				fixture.getPreferencesProperty();
		
		assertNotNull(response);
		assertTrue(response instanceof ReadOnlyObjectProperty);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#isDisplayedContentValid()}.
	 * @throws BackingStoreException 
	 */
	@Test
	void testIsDisplayedContentValid() throws BackingStoreException {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		concretePreferences.flush();
		concretePreferences.sync();
		
		fixture.setPreferences(childPreferences);
		
		concreteANodeNameTextField.setText(childPreferences.name());
		
		assertTrue(fixture.isDisplayedNameValid());
		assertTrue(fixture.isDisplayedContentValid());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#isDisplayedNameValid()}.
	 * @throws BackingStoreException 
	 */
	@Test
	void testIsDisplayedNameValid() throws BackingStoreException {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		concretePreferences.flush();
		concretePreferences.sync();
		
		fixture.setPreferences(childPreferences);
		
		concreteANodeNameTextField.setText(childPreferences.name());
		
		assertTrue(fixture.isDisplayedNameValid());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#isDisplayedTableContentValid()}.
	 * @throws BackingStoreException 
	 */
	@Test
	void testIsDisplayedTableContentValid() throws BackingStoreException {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		concretePreferences.flush();
		concretePreferences.sync();
		
		fixture.setPreferences(childPreferences);
		
		concreteANodeNameTextField.setText(childPreferences.name());
		
		assertTrue(fixture.isDisplayedTableContentValid());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#PropsPaneController(javafx.scene.control.TableColumn, javafx.scene.control.Label, javafx.scene.control.TableColumn, javafx.scene.control.TextField, javafx.scene.control.TableView, javafx.scene.control.Button, javafx.scene.control.Button, javafx.scene.control.TextField)}.
	 */
	@Test
	void testPropsPaneController() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#setEditing(boolean)}.
	 */
	@Test
	void testSetEditing() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setEditing(true);
		
		assertTrue(fixture.editing);
		assertTrue(!concretePropsPaneApplyButton.isDisabled());
		assertTrue(!concretePropsPaneCancelButton.isDisabled());
		
		fixture.setEditing(false);
		
		assertTrue(!fixture.editing);
		assertTrue(concretePropsPaneApplyButton.isDisabled());
		assertTrue(concretePropsPaneCancelButton.isDisabled());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#setNameFieldContent(java.util.prefs.Preferences)}.
	 */
	@Test
	void testSetNameFieldContent() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setNameFieldContent(childPreferences);
		
		assertEquals(CHILDPREFERENCESNAME, fixture.nodeNameTextField.getText());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#setPreferences(java.util.prefs.Preferences)}.
	 */
	@Test
	void testSetPreferences() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setPreferences(concretePreferences);
		
		assertEquals(concretePreferences, fixture.getPreferences());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#setPreferencesProp(java.util.prefs.Preferences)}.
	 */
	@Test
	void testSetPreferencesProp() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setPreferencesProp(childPreferences);
		
		assertEquals(childPreferences, fixture.getPreferences());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#setTableContent(java.util.prefs.Preferences)}.
	 */
	@Test
	void testSetTableContent() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		Preferences concretePreferences = Preferences.userRoot();
		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		fixture.setTableContent(childPreferences);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PropsPaneController#startEditing()}.
	 */
	@Test
	void testStartEditing() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
//		Preferences concretePreferences = Preferences.userRoot(); 
//		Preferences childPreferences = concretePreferences.node(CHILDPREFERENCESNAME);
		PropsPaneController fixture = new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		
		assertNotNull(fixture);
		
		assertTrue(!fixture.editing);
		
		fixture.startEditing();
		
		assertTrue(fixture.editing);
	}

}
