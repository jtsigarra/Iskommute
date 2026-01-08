package lrt;

import javafx.scene.Scene;
import javafx.scene.input.KeyCode;

public class InputHandler {
    public static void setupKeyBindings(Scene scene) {
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.SPACE) {
                if (SimulationSettings.speedMultiplier == 1.0) {
                    SimulationSettings.speedMultiplier = 15.0;
                } else {
                    SimulationSettings.speedMultiplier = 1.0;
                }
            }
        });
    }
}
