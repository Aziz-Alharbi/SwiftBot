final class RoutineSafety {
    static final int MAX_TURNS = 3;

    interface Sensor {
        double distance();
        void warn() throws InterruptedException;
        void turn();
    }

    static boolean clearPath(Sensor sensor) throws InterruptedException {
        for (int turns = 0; turns <= MAX_TURNS; turns++) {
            if (Thread.currentThread().isInterrupted()) throw new InterruptedException();
            double distance = sensor.distance();
            if (!Double.isFinite(distance) || distance <= 0) return false;
            if (distance >= 10) return true;
            sensor.warn();
            distance = sensor.distance();
            if (!Double.isFinite(distance) || distance <= 0) return false;
            if (distance >= 10) return true;
            if (turns == MAX_TURNS) return false;
            sensor.turn();
        }
        return false;
    }
}
