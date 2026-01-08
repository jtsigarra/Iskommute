package lrt;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Pane;

public final class WorldBuilder {

    private WorldBuilder() {}

    /**
     * Creates a flipped cartesian world inside a pannable ScrollPane.
     */
    public static World createWorld(double sceneWidth, double sceneHeight) {

        Group world = new Group();
        world.setScaleY(-1); // Cartesian Y-up

        Pane worldPane = new Pane(world);

        ScrollPane scrollPane = new ScrollPane(worldPane);
        scrollPane.setPannable(true);
        scrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.ALWAYS);
        scrollPane.setFitToWidth(false);
        scrollPane.setFitToHeight(false);

        Scene scene = new Scene(scrollPane, sceneWidth, sceneHeight);

        return new World(world, worldPane, scrollPane, scene);
    }
}
