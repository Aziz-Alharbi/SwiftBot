# SwiftBot QR dance

A Java program that reads a hexadecimal value from a QR code and uses its numeric representations to control movement and lighting.

[QR handling and robot control](src/dance.java) · [Conversion tests](test/ConversionsTest.java)

Use a compatible SwiftBot and its Java API for hardware operation. Codes from 01 to FF trigger the routine. Invalid values return to the button menu.

To test conversion logic without hardware, set JUNIT_CP to the classpath for JUnit 4 and Hamcrest.

```sh
mkdir -p out
javac -cp "$JUNIT_CP" -d out src/conversions.java test/ConversionsTest.java
java -cp "out:$JUNIT_CP" org.junit.runner.JUnitCore ConversionsTest
```

Compile the robot application with `javac -cp "lib/*" -d bin src/*.java` before using the Ant deployment target. Review device credentials and host identity before transfer.
