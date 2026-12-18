import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import swiftbot.Button;

import javax.imageio.ImageIO;

import swiftbot.ImageSize;

import swiftbot.SwiftBotAPI;
import swiftbot.Underlight;

public class dance {

	public static boolean shouldExit = false;

	private static boolean canPressAB = true;
	private static boolean canPressYX = true;

	private static ArrayList<String> hexarray = new ArrayList<>();
	private static int numOfPictures = 0;

	private static SwiftBotAPI API = new SwiftBotAPI();

	public static void main(String args[]) {

		System.out.println("                                                           ");
		System.out.println("                                                           ");
		System.out.println("                       WELCOME                                     ");
		System.out.println("                                                           ");
		System.out.println("                                                           ");

		API.enableButton(Button.Y, () -> {
			if (canPressYX == false) {
				return;
			}
			System.out.println("Button Y Pressed.");
			ScanQr();
		});

		API.enableButton(Button.X, () -> {
			if (!canPressYX) {
				return;
			}
			System.out.println("Button X Pressed.");

			shouldExit = true; // Set the flag to indicate program should exit
		});

		API.enableButton(Button.A, () -> {
			if (!canPressAB) {
				return;
			}
			System.out.println("Button A Pressed.");
			ScanQr();

		});

		API.enableButton(Button.B, () -> {
			if (!canPressAB) {
				return;
			}
			System.out.println("Button B Pressed.");

			System.exit(1);
		});

		ScanQr();

	}

	public static void ScanQr() {

		conversions m1 = new conversions();
		calculations m2 = new calculations();

		System.out.println("-----------------------------------------------------------");
		System.out.println("                                                           ");
		System.out.println("                     Scan a qr Code                          ");
		System.out.println("                                                           ");
		System.out.println("-----------------------------------------------------------");

		System.out.println("Taking a capture in 5 seconds..");

		try {
			Thread.sleep(5000);

			String qr = "";

			BufferedImage img = API.getQRImage();
			qr = API.decodeQRImage(img);

			hexarray.add(qr); // Add elements to the ArrayList

			if (!qr.isEmpty()) {
				System.out.println("QR Code scanned successfully.");
				System.out.println("QR Code value: " + qr);

				int decimal = m1.DecimalConversion(qr);
				
				if (decimal == 0) {
                    System.out.println("Scan a hexadecimal value from 01 to FF.");
                    handleButtonOptions();
                    canPressAB = true;
                    canPressYX = false;
					return;
				}
					
				String binary = m1.BinaryConversion(decimal);
				int oct = m1.OctalConversion(decimal);
				String hex = qr;
				int[] rbgValues = m2.lightsAssignments(qr);
				int octalValue = m2.CalculateSpeed(oct, decimal);
				DanceRoutine(binary, octalValue, decimal, rbgValues, hex, oct);

				try {
					displayScreen(hexarray);
				} catch (IOException e) {

					e.printStackTrace();
				}

			} else {
				System.out.println("No QR Code found. Please try again.");
				handleButtonOptions();
				canPressAB = true;
				canPressYX = false;
			}

		} catch (IllegalArgumentException e) {
			e.printStackTrace();
		} catch (InterruptedException e) {
		    Thread.currentThread().interrupt();
		}
	}
	
	public static boolean getcanPressAB(){
		return canPressAB;
	}

	static void setcanPressAB(boolean AB) {
		canPressAB = AB;
	}
	
	
	public static void DanceRoutine(String binary, int octalValue, int decimal, int[] rbgVal, String hex, int oct) {

		char[] binaryArray = binary.toCharArray();
		int duration = (binary.length() == 1) ? 1000 : 500;
		int speed = octalValue;
		int[] red = { 255, 0, 0 };
		try {

			API.fillUnderlights(rbgVal);
		} catch (Exception e) {

			e.printStackTrace();
		}

		System.out.println("--------------------------------------------------------------------------");
		System.out.println("The hexadecimal value: " + hex);
		System.out.println("Octal value: " + oct);
		System.out.println("Binary value: " + binary);
		System.out.println("Decimal value: " + decimal);
		System.out.println("Speed: " + speed);
		System.out.println("Red light value: " + rbgVal[0]);
		System.out.println("Green light value: " + rbgVal[1]);
		System.out.println("Blue light value: " + rbgVal[2]);
		System.out.println("--------------------------------------------------------------------------");

		for (int i = binaryArray.length - 1; i >= 0; i--) {
			char digit = binaryArray[i];

			if (digit == '1') {
				boolean obstacleDetected = false;

				do {
					double distance = API.useUltrasound();

					if (distance < 10) {
						try {
							// Turn on the front light and turn off the RGB
							API.disableUnderlights();
							API.setUnderlight(Underlight.FRONT_LEFT, red);
							Thread.sleep(1000);
						} catch (InterruptedException e) {
							e.printStackTrace();
						}

						// Check the distance again after waiting
						distance = API.useUltrasound();
						if (distance < 10) {
							// If the object is still close, perform the move
							API.move(50, -50, 500);
							obstacleDetected = true;
						}
					} else {
						obstacleDetected = false;
					}
				} while (obstacleDetected);

				// If no obstacle, move forward
				API.disableUnderlight(Underlight.FRONT_LEFT);
				API.fillUnderlights(rbgVal);
				moveForward(speed, duration);
				takePhoto(i);
			} else if (digit == '0') {
				// If digit is 0, just spin
				spin();
			}

			try {
				Thread.sleep(1000); // Adjust this sleep duration as needed
			} catch (InterruptedException e) {
				e.printStackTrace();
			}
		}
	}

	public static void displayScreen(ArrayList<String> hexarray) throws IOException {

		System.out.println("-------------------------------------------------------------------------------------------");
		System.out.println("                      Would you like to enter another hexadecimal number?");
		System.out.println("\n");
		System.out.println("\t\t\tYES=Y\t\t\t\t\tNO=X\t\t\t\t");
		System.out.println("-------------------------------------------------------------------------------------------");

		canPressYX = true;
		canPressAB = false;
		// Wait for the flag to be set
		while (!shouldExit) {
			// You can add a sleep to reduce CPU usage
			try {
				Thread.sleep(100);
			} catch (InterruptedException e) {
				e.printStackTrace();
			}

		}

		Collections.sort(hexarray);

		textfile(hexarray, numOfPictures);

		System.out.println("-------------------------------------------------------------------------------------------");
		System.out.println("all the entered hexadecimals:" + hexarray);
		System.out.println("Number of images taken and saved:" + numOfPictures);
		System.out.println("Folder location of the text file: /home/pi/Documents/thursday");
		System.out.println("-------------------------------------------------------------------------------------------");
		// Exit the program
		System.exit(0);
	}

	public static void textfile(ArrayList<String> hexarray, int numOfPictures) throws IOException {
		FileWriter myWriter = new FileWriter("c");

		BufferedWriter bw = new BufferedWriter(myWriter);
		for (String str : hexarray) {
			bw.write(str + "\n");
		}
		bw.write(numOfPictures);

		bw.close();

		myWriter.close();
	}

	private static void takePhoto(int uniqueNumber) {
		System.out.println("Taking photo");
		try {
			BufferedImage img = API.takeStill(ImageSize.SQUARE_144x144);
			ImageIO.write(img, "jpg", new File("/home/pi/Documents/thursday" + uniqueNumber + ".jpg"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		numOfPictures++;

	}

	private static void moveForward(int speed, int duration) {
		System.out.println("move forward");
		API.move(speed, speed, duration);
	}

	private static void spin() {
		System.out.println("Spinning");
		API.move(100, -100, 850);
	}

	public static void handleButtonOptions() {
		System.out.println("Press A to enter another value");
		System.out.println("Press B to exit");
		
		try {
			Thread.sleep(100);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}
	}

