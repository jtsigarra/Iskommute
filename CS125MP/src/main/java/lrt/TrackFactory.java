package lrt;

import java.util.ArrayList;
import java.util.List;

public final class TrackFactory {

    private static final double PADDING = 300;

    private TrackFactory() {}

    public static TrackPair build(World world) {

        List<double[]> sbPoints = LRTTrackPoints.southbound();
        List<double[]> nbPoints = LRTTrackPoints.northbound();

        // --- Compute bounds from raw points ---
        double minX = Math.min(
                sbPoints.stream().mapToDouble(p -> p[0]).min().getAsDouble(),
                nbPoints.stream().mapToDouble(p -> p[0]).min().getAsDouble()
        );
        double maxX = Math.max(
                sbPoints.stream().mapToDouble(p -> p[0]).max().getAsDouble(),
                nbPoints.stream().mapToDouble(p -> p[0]).max().getAsDouble()
        );
        double minY = Math.min(
                sbPoints.stream().mapToDouble(p -> p[1]).min().getAsDouble(),
                nbPoints.stream().mapToDouble(p -> p[1]).min().getAsDouble()
        );
        double maxY = Math.max(
                sbPoints.stream().mapToDouble(p -> p[1]).max().getAsDouble(),
                nbPoints.stream().mapToDouble(p -> p[1]).max().getAsDouble()
        );

        double centerX = (minX + maxX) / 2;
        double centerY = (minY + maxY) / 2;

        // --- Center points ---
        List<double[]> centeredSb = center(sbPoints, centerX, centerY);
        List<double[]> centeredNb = center(nbPoints, centerX, centerY);

        // --- Build tracks ---
        Track sbTrack = new TrackBuilder().drawPoints(centeredSb).build();
        Track nbTrack = new TrackBuilder().drawPoints(centeredNb).build();

        // --- Recompute bounds from segments ---
        for (TrackSegment s : sbTrack.getSegments()) {
            minX = Math.min(minX, Math.min(s.x1(), s.x2()));
            minY = Math.min(minY, Math.min(s.y1(), s.y2()));
            maxX = Math.max(maxX, Math.max(s.x1(), s.x2()));
            maxY = Math.max(maxY, Math.max(s.y1(), s.y2()));
        }
        for (TrackSegment s : nbTrack.getSegments()) {
            minX = Math.min(minX, Math.min(s.x1(), s.x2()));
            minY = Math.min(minY, Math.min(s.y1(), s.y2()));
            maxX = Math.max(maxX, Math.max(s.x1(), s.x2()));
            maxY = Math.max(maxY, Math.max(s.y1(), s.y2()));
        }

        // --- Apply world sizing ---
        world.pane().setPrefSize(
                (maxX - minX) + PADDING * 2,
                (maxY - minY) + PADDING * 2
        );

        world.root().setLayoutX(-minX + PADDING);
        world.root().setLayoutY(-minY + PADDING);

        return new TrackPair(sbTrack, nbTrack);
    }

    private static List<double[]> center(List<double[]> points, double cx, double cy) {
        List<double[]> result = new ArrayList<>();
        for (double[] p : points) {
            result.add(new double[]{p[0] - cx, p[1] - cy});
        }
        return result;
    }
}
