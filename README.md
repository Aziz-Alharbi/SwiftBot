# SwiftBot QR dance

A Java program that reads a hexadecimal value from a QR code and uses its numeric representations to control movement and lighting.

[QR handling and robot control](src/dance.java) · [Conversion tests](test/ConversionsTest.java)

Use a compatible SwiftBot and its Java API for hardware operation. Codes from 01 to FF trigger the routine. Invalid values return to the button menu.

To test conversion logic without hardware, set JUNIT_CP to the classpath for JUnit 4 and Hamcrest.

```sh
mkdir -p out
javac -cp "$JUNIT_CP" -d out src/conversions.java src/calculations.java src/RoutineSafety.java test/*.java
java -cp "out:$JUNIT_CP" org.junit.runner.JUnitCore ConversionsTest RoutineSafetyTest
```

An earlier version was tested on a physical SwiftBot. The current changes have been tested in software only.

The tests cover byte conversions, speed and light bounds, invalid distance readings and a simulated obstacle. They do not exercise motors or cameras.

## Hardware checklist

Use JDK 17 and the SwiftBot API supplied for your device. Compile with `javac -cp "lib/*" -d bin src/*.java`. The default Ant target packages locally. For an authorized device only, verify the SSH host key in your known hosts file, set `SWIFTBOT_PASSWORD` in your environment and use `ant -Dip_from_user=DEVICE_ADDRESS piremote`. Do not put passwords on the command line.

Use a clear test area. The obstacle check limits repeated turns before a forward step. It does not protect against every collision. Check the stop controls, sensor, motor directions and camera on the physical robot. Photos and a summary are saved under a unique run folder in `~/Documents/SwiftBot`. Avoid capturing people or private material.
