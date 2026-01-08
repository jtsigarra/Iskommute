package lrt;

public record TrackSegment(double x1km, double y1km,
                           double x2km, double y2km) {

    public TrackSegment toPixels() {
        double s = Track.PIXELS_PER_KM;
        return new TrackSegment(
                x1km * s, y1km * s,
                x2km * s, y2km * s
        );
    }

    public double length() {
        return Math.hypot(x2km - x1km, y2km - y1km);
    }

    // Now these are pixels internally
    public double x1() { return x1km; }
    public double y1() { return y1km; }
    public double x2() { return x2km; }
    public double y2() { return y2km; }
}

