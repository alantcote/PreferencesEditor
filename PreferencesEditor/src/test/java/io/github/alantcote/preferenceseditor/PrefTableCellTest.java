/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.jmock.Mockery;
import org.jmock.imposters.ByteBuddyClassImposteriser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class) 
class PrefTableCellTest {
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
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCell#PrefTableCell(io.github.alantcote.preferenceseditor.PropsPaneController, io.github.alantcote.preferenceseditor.String2StringConverter)}.
	 */
	@Test
	void testPrefTableCell() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		
		PropsPaneController concretePropsPaneController =
				new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		String2StringConverter concreteString2StringConverter =
				new String2StringConverter();
		PrefTableCell fixture = new PrefTableCell(
				concretePropsPaneController, concreteString2StringConverter);
		
		assertNotNull(fixture);
		assertEquals(concretePropsPaneController, fixture.propsPaneController);
		
		EventHandler<? super ContextMenuEvent> ocmr =
				fixture.getOnContextMenuRequested();
		assertNotNull(ocmr);
		assertTrue(ocmr instanceof PrefTableCellContextMenuRequestHandler);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCell#startEdit()}.
	 */
	@Test
	void testStartEdit() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		
		PropsPaneController concretePropsPaneController =
				new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		String2StringConverter concreteString2StringConverter =
				new String2StringConverter();
		PrefTableCell fixture = new PrefTableCell(
				concretePropsPaneController, concreteString2StringConverter);
		
		assertNotNull(fixture);
		
		fixture.startEdit();
		
		assertTrue(concretePropsPaneController.editing);
	}

}
