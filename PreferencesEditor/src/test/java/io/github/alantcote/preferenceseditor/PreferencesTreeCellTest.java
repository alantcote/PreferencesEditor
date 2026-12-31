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

import javafx.beans.property.ObjectProperty;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.ContextMenuEvent;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;

/**
 * 
 */
@ExtendWith(ApplicationExtension.class)
public class PreferencesTreeCellTest {
	public static final String CHILDNODENAME = "testPreference";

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
	 * Test method for {@link io.github.alantcote.preferenceseditor.PreferencesTreeCell#PreferencesTreeCell()}.
	 */
	@Test
	public void testPreferencesTreeCell() {
		PreferencesTreeCell fixture = new PreferencesTreeCell();
		
		assertNotNull(fixture);
		ObjectProperty<EventHandler<? super ContextMenuEvent>> ocmrp =
				fixture.onContextMenuRequestedProperty();
		EventHandler<? super ContextMenuEvent> eh = ocmrp.get();
		
		assertNotNull(eh);
		assertTrue(eh instanceof PrefCellContextMenuRequestHandler);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PreferencesTreeCell#textForPref(java.util.prefs.Preferences)}.
	 */
	@Test
	public void testTextForPref() {
		Preferences concreteParentPreferences = Preferences.userRoot();
		Preferences concreteChildPreferences = 
				concreteParentPreferences.node(CHILDNODENAME);
		String result = PreferencesTreeCell.textForPref(concreteChildPreferences);
		
		assertEquals(CHILDNODENAME, result);
		
		result = PreferencesTreeCell.textForPref(null);
		
		assertNull(result);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.PreferencesTreeCell#updateItem(java.util.prefs.Preferences, boolean)}.
	 */
	@Test
	public void testUpdateItemPreferencesBoolean() {
		Preferences concreteParentPreferences = Preferences.userRoot();
		Preferences concreteChildPreferences = 
				concreteParentPreferences.node(CHILDNODENAME);
		PreferencesTreeCell fixture = new PreferencesTreeCell();
		
		assertNotNull(fixture);
		
		// test with content-free Preferences node
		fixture.updateItem(concreteParentPreferences, true);
		
		assertNull(fixture.getText());
		assertNull(fixture.getGraphic());
		
		// test with normal Preferences node
		fixture.updateItem(concreteChildPreferences, false);
		
		assertEquals(CHILDNODENAME, fixture.getText());
		assertEquals(CHILDNODENAME, fixture.getTooltip().getText());
	}

}
