import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class ConversionsTest {
	@Test
	public void testOctalConversion() {
		// Test cases for OctalConversion method
		conversions converter = new conversions();
		assertEquals(0, converter.OctalConversion(0));
		assertEquals(10, converter.OctalConversion(8));
		assertEquals(20, converter.OctalConversion(16));
		assertEquals(77, converter.OctalConversion(63));
	}
	@Test
	public void testDecimalConversion() {
		// Test cases for DecimalConversion method
		conversions converter = new conversions();
		assertEquals(26, converter.DecimalConversion("1A"));
		assertEquals(255, converter.DecimalConversion("FF"));
		assertEquals(0, converter.DecimalConversion("G0"));
        assertEquals(0, converter.DecimalConversion("1G"));
        assertEquals(255, converter.DecimalConversion("ff"));
		assertEquals(0, converter.DecimalConversion("123"));
	}

	@Test
	public void testBinaryConversion() {
		// Test cases for BinaryConversion method
		conversions converter = new conversions();
		assertEquals("0", converter.BinaryConversion(0));
		assertEquals("101", converter.BinaryConversion(5));
		assertEquals("1100", converter.BinaryConversion(12));
		assertEquals("10111", converter.BinaryConversion(23));
	}
}
