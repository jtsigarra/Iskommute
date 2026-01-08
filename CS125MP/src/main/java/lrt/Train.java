package lrt;

import java.util.concurrent.ThreadLocalRandom;

public class Train implements Runnable {

    // --- Physical state ---
    private volatile double distanceMeters;
    private double speedMS = 0;
    private double brakeDistance = (speedMS * speedMS) / (2 * DEC_MS2);

    // --- Constants ---
    private static final double MAX_SPEED_MS = 40.0 / 3.6;
    private static final double ACC_MS2 = 1.1;
    private static final double DEC_MS2 = 1.3;

    // --- Control ---
    private final Track track;
    private Station target;
    private State state = State.ACCELERATING;
    private double dwellRemaining = 0;
    private volatile boolean running = true;
    private TrainController controller;

    private enum State {
        ACCELERATING,
        CRUISING,
        BRAKING,
        DWELLING,
        TERMINATED
    }

    public Train(Track track) {
        this.track = track;
    }

    public void startFrom(double km) {
        distanceMeters = km * 1000.0 + 1; // offset avoids station capture
        target = track.getNextStation(distanceMeters / 1000.0);
    }

    @Override
    public void run() {
        long last = System.nanoTime();

        while (running) {
            long now = System.nanoTime();
            double dt = Math.min((now - last) / 1e9, 0.05) * SimulationSettings.speedMultiplier;
            last = now;

            switch (state) {
                case ACCELERATING -> accelerate(dt);
                case CRUISING    -> cruise(dt);
                case BRAKING     -> brake(dt);
                case DWELLING    -> dwell(dt);
                case TERMINATED  -> running = false;
            }

            move(dt);

            try { Thread.sleep((long)(16 / SimulationSettings.speedMultiplier)); }
            catch (InterruptedException ignored) {}
        }
    }

    // ---------------- STATES ----------------

    private void accelerate(double dt) {
        speedMS = Math.min(speedMS + ACC_MS2 * dt, MAX_SPEED_MS);

        if (speedMS >= MAX_SPEED_MS * 0.98) {
            state = State.CRUISING;
        }

        if (shouldBrake()) {
            state = State.BRAKING;
        }
    }

    private void cruise(double dt) {
        if (shouldBrake()) {
            state = State.BRAKING;
        }
    }

    private void brake(double dt) {
        speedMS = Math.max(speedMS - DEC_MS2 * dt, 0);

        if (speedMS <= 0.1) {
            arriveAtStation();
        }
    }

    private void dwell(double dt) {
        dwellRemaining -= dt;
        if (dwellRemaining <= 0) {
            target.setOccupied(false);
            target = track.getNextStation(distanceMeters / 1000.0);
            state = State.ACCELERATING;
        }
    }

    // ---------------- LOGIC ----------------

    private boolean shouldBrake() {
        if (target == null) return false;

        double distance = Math.abs(target.getPositionKm() * 1000 - distanceMeters);
        double brakingDistance = (speedMS * speedMS) / (2 * DEC_MS2);
        return distance <= brakingDistance + 5;
    }

    private void arriveAtStation() {
        
        // Snap to station
        distanceMeters = target.getPositionKm() * 1000;
        speedMS = 0;

        // Occupy the station
        target.setOccupied(true);

        if (target.isSwitchingStation()) {
            // Free up the station since train is leaving the simulation
            target.setOccupied(false);

            // Add a waiting train to the linked depot (simulate switching track)
            Depot nextDepot = target.getNextDepot();
            if (nextDepot != null) {
                nextDepot.addTrain(); // add a new waiting train
            }

            // Terminate this train
            state = State.TERMINATED;
            running = false;

            if (controller != null) {
                controller.removeTrain(this);
            }
            return;
        }

        // Otherwise, start dwell at normal station
        dwellRemaining = ThreadLocalRandom.current().nextDouble(20, 40);
        state = State.DWELLING;
    }


    private void move(double dt) {
        if (state != State.DWELLING && state != State.TERMINATED) {
            distanceMeters += speedMS * dt;
        }
    }

    // ---------------- ACCESSORS ----------------

    public double[] getPosition() {
        return track.getPointAtKm(distanceMeters / 1000.0);
    }

    public Station getTarget() {
        return target;
    }

    public double getCurrentSpeedKmH() {
        return speedMS * 3.6;
    }

    public double getBrakeDistanceMeters() {
        return brakeDistance;
    }
    public double getDistanceMeters() {
        return distanceMeters;
    }

    public boolean isRunning() {
        return running;
    }


    public void setController(TrainController controller) {
        this.controller = controller;
    }


    public double getHeadingRadians() {
        double km = distanceMeters / 1000.0;
        double deltaKm = 0.01; // small offset to look ahead

        double[] current = track.getPointAtKm(km);
        double[] ahead = track.getPointAtKm(km + deltaKm);

        double dx = ahead[0] - current[0];
        double dy = ahead[1] - current[1];

        return Math.atan2(dy, dx);
    }

}
