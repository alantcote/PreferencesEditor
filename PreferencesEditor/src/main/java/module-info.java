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
	
	opens io.github.alantcote.preferenceseditor to javafx.fxml;
}