/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.jmock.Mockery;
import org.jmock.imposters.ByteBuddyClassImposteriser;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.input.PickResult;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class)
public class PrefTableCellContextMenuRequestHandlerTest {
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
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCellContextMenuRequestHandler#PrefTableCellContextMenuRequestHandler(io.github.alantcote.preferenceseditor.PrefTableCell, io.github.alantcote.preferenceseditor.PropsPaneController)}.
	 */ 
	@Test
	public void testPrefTableCellContextMenuRequestHandler() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		TableColumn<Preference, String> concreteTableColumn =
				new TableColumn<Preference, String>();
		
		PropsPaneController concretePropsPaneController =
				new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		PrefTableCellFactory concretePrefTableCellFactory =
				new PrefTableCellFactory(concretePropsPaneController);
		TableCell<Preference,String> concretePrefTableCell =
				concretePrefTableCellFactory.call(concreteTableColumn);
		PrefTableCellContextMenuRequestHandler fixture =
				new PrefTableCellContextMenuRequestHandler(
						(PrefTableCell)
						concretePrefTableCell, concretePropsPaneController);
		
		assertNotNull(fixture);
		assertEquals(concretePrefTableCell, fixture.prefTableCell);
		assertEquals(concretePropsPaneController, fixture.propsPaneController);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCellContextMenuRequestHandler#handle(javafx.scene.input.ContextMenuEvent)}.
	 */
	@Test
	public void testHandle() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
		TableColumn<Preference, String> concreteTableColumn =
				new TableColumn<Preference, String>();
		
		PropsPaneController concretePropsPaneController =
				new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		PrefTableCellFactory concretePrefTableCellFactory =
				new PrefTableCellFactory(concretePropsPaneController);
		TableCell<Preference,String> concretePrefTableCell =
				concretePrefTableCellFactory.call(concreteTableColumn);
		PrefTableCellContextMenuRequestHandler fixture =
				new PrefTableCellContextMenuRequestHandler(
						(PrefTableCell)
						concretePrefTableCell, concretePropsPaneController);
		
		assertNotNull(fixture);
		
		ContextMenuEvent concreteContextMenuEvent =
				new ContextMenuEvent(
						ContextMenuEvent.CONTEXT_MENU_REQUESTED, 0, 0, 5, 5,
						false, new PickResult(concretePrefTableCell, 0, 0));
		
		fixture.handle(concreteContextMenuEvent);
	}

}
