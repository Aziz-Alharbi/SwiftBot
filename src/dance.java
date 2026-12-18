import java.awt.image.BufferedImage;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

import swiftbot.Button;

import javax.imageio.ImageIO;

import swiftbot.ImageSize;

import swiftbot.SwiftBotAPI;
import swiftbot.Underlight;

public class dance {

    private static final java.util.concurrent.BlockingQueue<Button> choices =
            new java.util.concurrent.ArrayBlockingQueue<>(1);
    private static final java.nio.file.Path output = java.nio.file.Path.of(
            System.getProperty("user.home"), "Documents", "SwiftBot", java.util.UUID.randomUUID().toString());

    private static ArrayList<String> hexarray = new ArrayList<>();
    private static int numOfPictures = 0;

    private static SwiftBotAPI API = new SwiftBotAPI();

    public static void main(String args[]) {

        System.out.println("                                                           ");
        System.out.println("                                                           ");
        System.out.println("                       WELCOME                                     ");
        System.out.println("                                                           ");
        System.out.println("                                                           ");

        for (Button button : new Button[]{Button.A, Button.B, Button.X, Button.Y}) {
            API.enableButton(button, () -> choices.offer(button));
        }
        try {
            java.nio.file.Files.createDirectories(output);
            while (true) {
                boolean valid = scanQr();
                choices.clear();
                System.out.println(valid ? "Y: scan again, X: finish" : "A: retry, B: finish");
                Button choice;
                do {
                    choice = choices.take();
                } while (valid ? choice != Button.Y && choice != Button.X
                               : choice != Button.A && choice != Button.B);
                if (choice == Button.X || choice == Button.B) break;
            }
            Collections.sort(hexarray);
            try (BufferedWriter writer = java.nio.file.Files.newBufferedWriter(output.resolve("summary.txt"))) {
                for (String hex : hexarray) writer.write(hex + System.lineSeparator());
                writer.write("Photos saved: " + numOfPictures + System.lineSeparator());
            }
            System.out.println("Results saved in " + output);
        } catch (InterruptedException interrupted) {
            Thread.currentThread().interrupt();
        } catch (IOException failure) {
            System.err.println("Cannot save results: " + failure.getMessage());
        } finally {
            API.disableUnderlights();
        }
    }

    private static boolean scanQr() throws InterruptedException {
        System.out.println("Scanning in five seconds");
        Thread.sleep(5000);
        String qr = API.decodeQRImage(API.getQRImage());
        calculations calc = new calculations();
        int decimal = calc.DecimalConversion(qr);
        if (decimal == 0) {
            System.out.println("Scan a hexadecimal value from 01 to FF.");
            return false;
        }
        hexarray.add(qr);
        int oct = calc.OctalConversion(decimal);
        DanceRoutine(calc.BinaryConversion(decimal), calc.CalculateSpeed(oct, decimal),
                decimal, calc.lightsAssignments(qr), qr, oct);
        return true;
    }

    public static void DanceRoutine(String binary, int octalValue, int decimal, int[] rbgVal, String hex, int oct) throws InterruptedException {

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
                boolean clear = RoutineSafety.clearPath(new RoutineSafety.Sensor() {
                    public double distance() { return API.useUltrasound(); }
                    public void warn() throws InterruptedException {
                        API.disableUnderlights();
                        API.setUnderlight(Underlight.FRONT_LEFT, red);
                        Thread.sleep(1000);
                    }
                    public void turn() { API.move(50, -50, 500); }
                });
                if (!clear) {
                    System.out.println("Routine stopped. Check the sensor and path.");
                    return;
                }

                // If no obstacle, move forward
                API.disableUnderlight(Underlight.FRONT_LEFT);
                API.fillUnderlights(rbgVal);
                moveForward(speed, duration);
                takePhoto(i);
            } else if (digit == '0') {
                // If digit is 0, just spin
                spin();
            }

            Thread.sleep(1000);
        }
    }

    private static void takePhoto(int step) {
        try {
            BufferedImage img = API.takeStill(ImageSize.SQUARE_144x144);
            File photo = output.resolve("photo-" + numOfPictures + "-step-" + step + ".jpg").toFile();
            if (ImageIO.write(img, "jpg", photo)) numOfPictures++;
        } catch (IOException failure) {
            System.err.println("Photo was not saved: " + failure.getMessage());
        }
    }

    private static void moveForward(int speed, int duration) {
        System.out.println("move forward");
        API.move(speed, speed, duration);
    }

    private static void spin() {
        System.out.println("Spinning");
        API.move(100, -100, 850);
    }
}
