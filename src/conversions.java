

import static org.junit.Assert.assertEquals;

import org.junit.Test;

import swiftbot.Button;
import swiftbot.SwiftBotAPI;

public class conversions {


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
		assertEquals(0, converter.DecimalConversion("123"));
	}

	@Test
	public void testBinaryConversion() {
		// Test cases for BinaryConversion method
		conversions converter = new conversions();
		assertEquals("0", converter.BinaryConversion(0));
		assertEquals("101", converter.BinaryConversion(5));
		assertEquals("1100", converter.BinaryConversion(12));
		assertEquals("11011", converter.BinaryConversion(27));
	}

	public int OctalConversion(int decimal) {
		StringBuilder oct = new StringBuilder();
		if (decimal == 0) {
			return 0;
		}
		while (decimal > 0) {
			oct.insert(0, decimal % 8);

			decimal = decimal / 8;

		}
		String octalString = oct.length() > 0 ? oct.toString() : "0";
		return Integer.parseInt(octalString);

	}
	public int DecimalConversion(String qr) {

		int decimal = 0;

		String hex = qr.toUpperCase();

		String digits = "0123456789ABCDEF";

		boolean errorOccurred = false;

		for (int i = 0; i < hex.length(); i++) {
			char c = hex.charAt(i);
			int d = digits.indexOf(c);
			
			if (hex.length() > 2 || d == -1) {
				errorOccurred = true; // Set the flag to true to indicate an error occurred
				break;
			}

			decimal = 16 * decimal + d;
		}

		if (errorOccurred) {
			// Print the error message and handle button options
			if (hex.length() > 2) {
				System.out.println("Error: Hexadecimal input has more than two digits");			

		} else {
			System.out.println("Error: Invalid hexadecimal character '" + hex.charAt(hex.length() - 1) + "'"
					+ "it should be 0-9 or A-F");

		}
		dance.handleButtonOptions();
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
		//dance.canPressAB = true;
		dance.setcanPressAB(true);

		}
		return decimal; // Return the calculated decimal value
	}


	public String BinaryConversion(int decimal) {

		StringBuilder bina = new StringBuilder();
		if (decimal == 0) {
			return "0";
		}
		while (decimal > 0) {
			bina.insert(0, decimal % 2);

			decimal = decimal / 2;

		}
		return bina.length() > 0 ? bina.toString() : "0";

	}

}