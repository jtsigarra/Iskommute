package lrt;

public class Station {

    private final String name;
    private final double positionKm;
    private static final double depotLength = 0.275;
    private final Depot nextDepot;
    private volatile boolean occupied = false;

    public Station(String name, double positionKm) {
        this.name = name;
        this.positionKm = positionKm + depotLength;
        this.nextDepot = null;
    }

    public Station(String name, double positionKm, Depot nextDepot) {
        this.name = name;
        this.positionKm = positionKm + depotLength;
        this.nextDepot = nextDepot;
    }

    public String getName() {
        return name;
    }

    public double getPositionKm() {
        return positionKm;
    }

    public boolean isOccupied() {
        return occupied;
    }

    public void setOccupied(boolean occupied) {
        this.occupied = occupied;
    }

    public boolean isSwitchingStation() {
        return nextDepot != null;
    }

    public Depot getNextDepot() {
        return nextDepot;
    }
}
