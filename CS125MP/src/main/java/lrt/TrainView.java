package lrt;

import javafx.scene.Group;
import javafx.scene.control.Tooltip;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.util.Duration;

public class TrainView extends Group {

    private final Train train;
    private final Rectangle body;
    private final Tooltip speedTooltip; // << add tooltip
    private double lastAngle = 0; // for smooth rotation

    public TrainView(Train train) {
        this.train = train;

        // --- Visual rectangle ---
        body = new Rectangle(20, 10, Color.BLACK);
        body.setTranslateX(-10); // center rectangle
        body.setTranslateY(-5);
        getChildren().add(body);

        // --- Speed tooltip ---
        speedTooltip = new Tooltip();
        speedTooltip.setShowDelay(Duration.millis(100));
        speedTooltip.setHideDelay(Duration.millis(100));
        speedTooltip.setAutoHide(true);

        // attach tooltip to the whole TrainView
        Tooltip.install(this, speedTooltip);
    }

    public Train getTrain() {
        return train;
    }

    public void update() {
        // --- Position ---
        double[] pos = train.getPosition();
        setTranslateX(pos[0]);
        setTranslateY(pos[1]);

        // --- Heading ---
        double targetAngle = Math.toDegrees(train.getHeadingRadians());

        // Smooth rotation
        double smoothedAngle = lastAngle + (targetAngle - lastAngle) * 0.2;
        setRotate(smoothedAngle);
        lastAngle = smoothedAngle;

        // --- Update tooltip text with current speed ---
        double speedKmh = train.getCurrentSpeedKmH();
        speedTooltip.setText(String.format("Speed: %.1f km/h", speedKmh));
    }
}
