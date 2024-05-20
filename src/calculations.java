

public class calculations extends conversions {

	private static final int MAX_SPEED_LIMIT = 100;
	
	
    
	public int[] lightsAssignments(String qr) {

		int redValue = DecimalConversion(qr);

		int greenValue = (redValue % 80) * 3;

		int blueValue = Math.max(redValue, greenValue);

		return new int[] { redValue, blueValue, greenValue };
	}

	
	
	
	
	
	
	
	public int CalculateSpeed(int oct, int decimal) {

		conversions m1 = new conversions();
		int octalSpeed = m1.OctalConversion(decimal);

		if (octalSpeed < 50) {
			// 4a: If octal speed is smaller than 50, set speed to octal number + 50
			return octalSpeed = octalSpeed + 50;
		} else if (octalSpeed > MAX_SPEED_LIMIT) {
			// 4b: If octal speed exceeds the maximum limit, set speed to maximum limit
			return MAX_SPEED_LIMIT;
		} else {
			// Otherwise, use the octal speed as is
			return octalSpeed;
		}

	}
}


































