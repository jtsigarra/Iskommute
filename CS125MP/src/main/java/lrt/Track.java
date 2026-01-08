package lrt;

import java.util.ArrayList;
import java.util.List;

public class Track {

    public static final double PIXELS_PER_KM = 100.0;

    private final List<TrackSegment> segments;
    private final List<Double> cumulativeLengths = new ArrayList<>();
    private final double totalLengthPx;
    private final List<Station> stations = new ArrayList<>();

    public Track(List<TrackSegment> segmentsKm) {
        // Convert km → px once
        this.segments = segmentsKm.stream().map(TrackSegment::toPixels).toList();

        double sum = 0;
        for (TrackSegment s : this.segments) {
            cumulativeLengths.add(sum);
            sum += s.length();
        }
        totalLengthPx = sum;
    }

    public void addStation(Station s) {
        stations.add(s);
    }

    public Station getNextStation(double currentKm) {
        for (Station s : stations) {
            if (s.getPositionKm() > currentKm) return s;
        }
        return null;
    }


    public double getTotalLengthKm() {
        return totalLengthPx / PIXELS_PER_KM;
    }

    public double[] getPointAtKm(double km) {
        return getPointAtPx(km * PIXELS_PER_KM);
    }

    private double[] getPointAtPx(double px) {
        px = Math.max(0, Math.min(px, totalLengthPx));

        for (int i = 0; i < segments.size(); i++) {
            TrackSegment s = segments.get(i);
            double start = cumulativeLengths.get(i);
            double end = start + s.length();

            if (px <= end) {
                double t = (px - start) / s.length();
                double x = s.x1() + t * (s.x2() - s.x1());
                double y = s.y1() + t * (s.y2() - s.y1());
                return new double[]{x, y};
            }
        }
        return new double[]{0, 0};
    }

    public List<Station> getStations() {
        return stations;
    }

    public List<TrackSegment> getSegments() {
        return segments;
    }
}

