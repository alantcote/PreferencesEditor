/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.Assert.*;

import java.util.prefs.Preferences;

import org.jmock.Mockery;
import org.jmock.imposters.ByteBuddyClassImposteriser;
import org.junit.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testfx.framework.junit5.ApplicationExtension;
import org.testfx.framework.junit5.Start;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TreeCell;
import javafx.scene.control.TreeView;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class)
public class PreferencesTreeCellFactoryTest {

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
	 * Test method for {@link io.github.alantcote.preferenceseditor.PreferencesTreeCellFactory#PreferencesTreeCellFactory()}.
	 */
	@Test
	public void testPreferencesTreeCellFactory() {
		PreferencesTreeCellFactory fixture = new PreferencesTreeCellFactory();
		
		assertNotNull(fixture);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PreferencesTreeCellFactory#call(javafx.scene.control.TreeView)}.
	 */
	@Test
	public void testCall() {
		TreeView<Preferences> concreteTreeView = new TreeView<>();
		PreferencesTreeCellFactory fixture = new PreferencesTreeCellFactory();
		
		assertNotNull(fixture);
		
		TreeCell<Preferences> returned = fixture.call(concreteTreeView);
		
		assertNotNull(returned);
		assertTrue(returned instanceof PreferencesTreeCell);
	}

}
