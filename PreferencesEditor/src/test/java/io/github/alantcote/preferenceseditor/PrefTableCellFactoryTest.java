/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.jupiter.api.Assertions.*;

import org.jmock.Mockery;
import org.jmock.imposters.ByteBuddyClassImposteriser;
import org.junit.jupiter.api.Test;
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
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class)
class PrefTableCellFactoryTest {
	Mockery context = new Mockery() {{
        setImposteriser(ByteBuddyClassImposteriser.INSTANCE);
    }};

//	private static final String TESTDEF = "TESTDEF";
//	private static final String TESTKEY = "TESTKEY";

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
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCellFactory#call(javafx.scene.control.TableColumn)}.
	 */
	@Test
	void testCall() {
		TableView<Preference> concreteTable = new TableView<>();
		TableColumn<Preference, String> concreteDefColumn = new TableColumn<>();
		Label concreteErrMssgLabel = new Label();
		TableColumn<Preference, String> concreteKeyColumn = new TableColumn<>();
		TextField concreteANodeNameTextField = new TextField();
		Button concretePropsPaneApplyButton = new Button();
		Button concretePropsPaneCancelButton = new Button();
		TextField concretePropsPaneNameField = new TextField();
//		Preference concretePreference = new Preference(TESTKEY, TESTDEF);
		TableColumn<Preference, String> concreteTableColumn =
				new TableColumn<Preference, String>();
		
		PropsPaneController concretePropsPaneController =
				new PropsPaneController(concreteDefColumn,
				concreteErrMssgLabel, concreteKeyColumn,
				concreteANodeNameTextField, concreteTable,
				concretePropsPaneApplyButton, concretePropsPaneCancelButton,
				concretePropsPaneNameField);
		PrefTableCellFactory fixture =
				new PrefTableCellFactory(concretePropsPaneController);
		
		assertNotNull(fixture);
		
		TableCell<Preference,String> result = fixture.call(concreteTableColumn);
		
		assertNotNull(result);
		assertTrue(result instanceof TableCell<Preference,String>);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PrefTableCellFactory#PrefTableCellFactory(io.github.alantcote.preferenceseditor.PropsPaneController)}.
	 */
	@Test
	void testPrefTableCellFactory() {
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
		PrefTableCellFactory fixture =
				new PrefTableCellFactory(concretePropsPaneController);
		
		assertNotNull(fixture);
		assertEquals(concretePropsPaneController, fixture.propsPaneController);
	}

}
