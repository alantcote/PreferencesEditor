/**
 * 
 */
package io.github.alantcote.preferenceseditor;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

/**
 * 
 */
class String2StringConverterTest {

	private static final String SAMPLESTRING = "sample string";

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.String2StringConverter#String2StringConverter()}.
	 */
	@Test
	void testString2StringConverter() {
		String2StringConverter fixture = new String2StringConverter();
		
		assertNotNull(fixture);
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.String2StringConverter#fromString(java.lang.String)}.
	 */
	@Test
	void testFromStringString() {
		String2StringConverter fixture = new String2StringConverter();
		
		assertNotNull(fixture);
		
		assertEquals(SAMPLESTRING, fixture.fromString(SAMPLESTRING));
	}

	/**
	 * Test method for {@link io.github.alantcote.preferenceseditor.String2StringConverter#toString(java.lang.String)}.
	 */
	@Test
	void testToStringString() {
		String2StringConverter fixture = new String2StringConverter();
		
		assertNotNull(fixture);
		
		assertEquals(SAMPLESTRING, fixture.toString(SAMPLESTRING));
	}

}
