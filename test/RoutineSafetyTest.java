import org.junit.Test;
import static org.junit.Assert.*;

public class RoutineSafetyTest {
    static class FakeSensor implements RoutineSafety.Sensor {
        int reads, warnings, turns;
        final double[] samples;
        FakeSensor(double... samples) { this.samples = samples; }
        public double distance() { return samples[Math.min(reads++, samples.length - 1)]; }
        public void warn() { warnings++; }
        public void turn() { turns++; }
    }

    @Test public void noMovementOnInvalidReading() throws Exception {
        for (double value : new double[]{0, -1, Double.NaN, Double.POSITIVE_INFINITY}) {
            FakeSensor sensor = new FakeSensor(value);
            assertFalse(RoutineSafety.clearPath(sensor));
            assertEquals(0, sensor.turns);
        }
    }

    @Test public void boundsRepeatedTurns() throws Exception {
        FakeSensor sensor = new FakeSensor(3);
        assertFalse(RoutineSafety.clearPath(sensor));
        assertEquals(3, sensor.turns);
    }

    @Test public void rechecksBeforeTurning() throws Exception {
        FakeSensor sensor = new FakeSensor(4, 12);
        assertTrue(RoutineSafety.clearPath(sensor));
        assertEquals(1, sensor.warnings);
        assertEquals(0, sensor.turns);
    }

    @Test public void readsAgainAfterTurn() throws Exception {
        FakeSensor sensor = new FakeSensor(4, 4, 20);
        assertTrue(RoutineSafety.clearPath(sensor));
        assertEquals(1, sensor.turns);
    }

    @Test public void checksAllByteValues() {
        calculations calc = new calculations();
        for (int i = 1; i <= 255; i++) {
            String hex = Integer.toHexString(i);
            assertEquals(i, calc.DecimalConversion(hex));
            assertEquals(i, Integer.parseInt(calc.BinaryConversion(i), 2));
            assertEquals(i, Integer.parseInt(String.valueOf(calc.OctalConversion(i)), 8));
            int speed = calc.CalculateSpeed(calc.OctalConversion(i), i);
            assertTrue(speed >= 50 && speed <= 100);
            for (int value : calc.lightsAssignments(hex)) assertTrue(value >= 0 && value <= 255);
        }
    }
}
