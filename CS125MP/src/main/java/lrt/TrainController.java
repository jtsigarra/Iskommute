package lrt;

import java.util.ArrayList;
import java.util.List;

public class TrainController {

    private final List<Train> activeTrains = new ArrayList<>();
    private final Track track;

    public TrainController(Track track) {
        this.track = track;
    }

    public List<Train> getActiveTrains() {
        return activeTrains;
    }

    /**
     * Try to deploy a train from the depot.
     * Only deploys if the nearest train ahead is at least as far as the second station.
     */
    public synchronized boolean tryDeployTrain(Depot depot) {

        Train nextTrain = depot.peekNextTrain();
        if (nextTrain == null) return false;

        List<Station> stations = track.getStations();
        if (stations.size() < 2) return false; // need at least 2 stations for this check

        double depotMeters = depot.getPositionKm() * 1000;
        Station firstStation = stations.get(0);
        Station secondStation = stations.get(1);
        double firstStationMeters = firstStation.getPositionKm() * 1000;
        double secondStationMeters = secondStation.getPositionKm() * 1000;

        // Check spacing between depot and first train
        for (Train train : activeTrains) {
            double pos = train.getDistanceMeters();
            if (pos >= depotMeters && pos < firstStationMeters) {
                return false; // too close to another train
            }
        }

        // Check spacing between depot and first train
        for (Train train : activeTrains) {
            double pos = train.getDistanceMeters();
            double brakingDistance = train.getBrakeDistanceMeters();
            if (secondStationMeters - brakingDistance >= pos) {
                return false;
            }
        }

        // --- NEW: Prevent deployment if 2+ trains are within the second station distance ---
        int countNearSecondStation = 0;
        for (Train train : activeTrains) {
            double pos = train.getDistanceMeters();
            if (pos < secondStationMeters) {
                countNearSecondStation++;
                if (countNearSecondStation >= 2) {
                    return false; // too crowded, cannot deploy
                } else if (countNearSecondStation >= 2 && secondStation.isOccupied()) {
                    return false;
                }
            }
        }

        // ✅ Spacing clear and first station free → deploy
        Train deployTrain = depot.nextTrain();
        deploy(deployTrain, depot);
        return true;
    }


    private void deploy(Train train, Depot depot) {
        train.setController(this);   
        train.startFrom(depot.getPositionKm());
        activeTrains.add(train);
        new Thread(train).start();
    }

    /**
     * Automatically deploy trains while there are trains waiting.
     * Continuously checks the depot every 0.5s.
     */
    public void startAutoDeployment(Depot depot) {
        new Thread(() -> {
            try {
                while (true) {
                    tryDeployTrain(depot);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }).start();
    }

    public synchronized void removeTrain(Train train) {
        activeTrains.remove(train);
    }
}
