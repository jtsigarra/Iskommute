package lrt;

import java.util.ArrayList;
import java.util.List;

public class TrackBuilder {
        private final List<TrackSegment> segments = new ArrayList<>();
        private double currentX, currentY;

        public TrackBuilder moveTo(double x, double y) { 
            currentX = x; 
            currentY = y; 
            return this; 
        }

        public TrackBuilder lineTo(double x, double y) {
            segments.add(new TrackSegment(currentX, currentY, x, y));
            currentX = x; currentY = y;
            return this;
        }

        public TrackBuilder drawPoints(List<double[]> points) {
            if (points == null || points.size() < 2) 

                return this;

            moveTo(points.get(0)[0], points.get(0)[1]);
            for (int i = 1; i < points.size(); i++) {
                lineTo(points.get(i)[0], points.get(i)[1]);
            }
            return this;
        }

        public Track build() { 
            return new Track(segments); 
        }
    }
