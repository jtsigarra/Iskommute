package lrt;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Line;

public class TrackView extends Group {
    public TrackView(Track track) {
        for (TrackSegment s : track.getSegments()) {
            Line line = new Line(s.x1(), s.y1(), s.x2(), s.y2());
            line.setStrokeWidth(5);
            line.setStroke(Color.DARKGRAY);
            getChildren().add(line);
        }
    }
}
