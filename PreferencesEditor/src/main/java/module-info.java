/**
 * The PreferencesEditor module.
 * @author alantcote
 *
 */
module preferenceseditor {
	exports io.github.alantcote.preferenceseditor;
	
	requires fxutilities;
	requires transitive java.prefs;
	requires javafx.base;
	requires transitive javafx.controls;
	requires javafx.fxml;
	requires transitive javafx.graphics;
	requires javafx.web;
//	requires jmock;
	requires org.hamcrest;
//	requires jmock.imposters;
//	requires org.testfx.junit5;
	requires org.junit.jupiter.api;
	
	opens io.github.alantcote.preferenceseditor to javafx.fxml;
}