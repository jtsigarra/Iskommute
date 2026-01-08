package lrt;

import java.util.ArrayList;
import java.util.List;

public class Depot {

    private final Track track;
    private final double positionKm;
    private final List<Train> waitingTrains = new ArrayList<>();

    public Depot(double positionKm, Track track) {
        this.positionKm = positionKm;
        this.track = track;
    }

    public synchronized void addTrain() {
        Train train = new Train(track); // create a new train on this depot’s track
        waitingTrains.add(train);       // add it to the waiting queue
    }

    public synchronized Train peekNextTrain() {
        if (waitingTrains.isEmpty()) return null;
        return waitingTrains.get(0);
    }

    // Fill the depot with a number of trains
    public void generateTrains(int count) {
        for (int i = 0; i < count; i++) {
            waitingTrains.add(new Train(track));
        }
    }

    // Get the next train to deploy (FIFO)
    public synchronized Train nextTrain() {
        if (waitingTrains.isEmpty()) return null;
        return waitingTrains.remove(0);
    }

    public synchronized int getWaitingCount() {
        return waitingTrains.size();
    }

    public double getPositionKm() {
        return positionKm;
    }
}
