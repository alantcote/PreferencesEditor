/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import javafx.beans.property.StringProperty;

/**
 * 
 */
class PreferenceTest {
	public static final String OTHERDEF = "otherDef";
	public static final String OTHERKEY = "otherKey";
	public static final String SAMPLEDEF = "sampleDef";
	public static final String SAMPLEKEY = "sampleKey";

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#getDef()}.
	 */
	@Test
	void testGetDef() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);

		assertEquals(SAMPLEDEF, fixture.getDef());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#getDefProperty()}.
	 */
	@Test
	void testGetDefProperty() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);
		
		StringProperty dp = fixture.getDefProperty();
		assertNotNull(dp);
		assertEquals(SAMPLEDEF, dp.get());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#getKey()}.
	 */
	@Test
	void testGetKey() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);

		assertEquals(SAMPLEKEY, fixture.getKey());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#getKeyProperty()}.
	 */
	@Test
	void testGetKeyProperty() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);
		
		StringProperty kp = fixture.getKeyProperty();
		assertNotNull(kp);
		assertEquals(SAMPLEKEY, kp.get());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#Preference(java.lang.String, java.lang.String)}.
	 */
	@Test
	void testPreference() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);
		
		assertEquals(SAMPLEKEY, fixture.getKey());
		assertEquals(SAMPLEDEF, fixture.getDef());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#setDef(java.lang.String)}.
	 */
	@Test
	void testSetDef() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);

		assertEquals(SAMPLEDEF, fixture.getDef());
		
		fixture.setDef(OTHERDEF);

		assertEquals(OTHERDEF, fixture.getDef());
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.Preference#setKey(java.lang.String)}.
	 */
	@Test
	void testSetKey() {
		Preference fixture = new Preference(SAMPLEKEY, SAMPLEDEF);
		
		assertNotNull(fixture);

		assertEquals(SAMPLEKEY, fixture.getKey());
		
		fixture.setKey(OTHERKEY);

		assertEquals(OTHERKEY, fixture.getKey());
	}

}
