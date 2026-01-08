package lrt;

import javafx.scene.Group;
import javafx.scene.control.Tooltip;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;

public class StationView extends Group {

    private final Station station;
    private final Circle marker;

    public StationView(Station station, Track track) {
        this.station = station;

        double[] pos = track.getPointAtKm(station.getPositionKm());

        // station marker
        marker = new Circle(0, 0, 6);
        marker.setFill(station.isOccupied() ? Color.RED : Color.GREEN);

        Tooltip tooltip = new Tooltip(station.getName());
        tooltip.setShowDelay(Duration.millis(150));
        tooltip.setHideDelay(Duration.millis(100));
        tooltip.setAutoHide(true);

        Tooltip.install(this, tooltip);

        setTranslateX(pos[0]);
        setTranslateY(pos[1]);

        getChildren().addAll(marker);
    }

    public Station getStation() {
        return station;
    }

    /** Call this every frame to update color based on occupancy */
    public void update() {
        if (station.isOccupied()) {
            marker.setFill(Color.RED);
        } else {
            marker.setFill(Color.GREEN);
        }
    }
}
