package lrt;

import java.util.ArrayList;
import java.util.List;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {

        // --- World setup ---
        World world = WorldBuilder.createWorld(800, 600);

        // --- Build tracks (ALL geometry hidden here) ---
        TrackPair tracks = TrackFactory.build(world);
        Track sbTrack = tracks.southbound();
        Track nbTrack = tracks.northbound();

        // --- Draw tracks ---
        world.root().getChildren().addAll(
            new TrackView(sbTrack),
            new TrackView(nbTrack)
        );

        // --- Depots ---
        Depot fpjDepot = new Depot(0, nbTrack);
        Depot drSantosDepot = new Depot(0, sbTrack);

        LRTStations.setupSouthbound(sbTrack, drSantosDepot);
        LRTStations.setupNorthbound(nbTrack, fpjDepot);

        // --- Station views ---
        sbTrack.getStations().forEach(s -> world.root().getChildren().add(new StationView(s, sbTrack)));
        nbTrack.getStations().forEach(s -> world.root().getChildren().add(new StationView(s, nbTrack)));

        // --- Trains ---
        fpjDepot.generateTrains(10);
        drSantosDepot.generateTrains(10);

        // --- Train controllers ---
        TrainController sbController = new TrainController(sbTrack);
        TrainController nbController = new TrainController(nbTrack);

        // Automatically deploy trains according to spacing rules
        sbController.startAutoDeployment(fpjDepot);
        nbController.startAutoDeployment(drSantosDepot);

        List<TrainView> trainViews = new ArrayList<>();
        List<StationView> stationViews = new ArrayList<>();

        // --- Create StationViews and keep a reference for updating ---
        sbTrack.getStations().forEach(s -> {
            StationView sv = new StationView(s, sbTrack);
            stationViews.add(sv);
            world.root().getChildren().add(sv);
        });

        nbTrack.getStations().forEach(s -> {
            StationView sv = new StationView(s, nbTrack);
            stationViews.add(sv);
            world.root().getChildren().add(sv);
        });

        // --- Animation ---
        new AnimationTimer() {
            @Override
            public void handle(long now) {

                // --- Dynamically add TrainViews for newly deployed trains ---
                sbController.getActiveTrains().forEach(t -> {
                    if (trainViews.stream().noneMatch(v -> v.getTrain() == t)) {
                        TrainView view = new TrainView(t);
                        trainViews.add(view);
                        world.root().getChildren().add(view);
                    }
                });

                trainViews.removeIf(view -> {
                    if (!view.getTrain().isRunning()) {
                        world.root().getChildren().remove(view);
                        return true;
                    }
                    return false;
                });

                nbController.getActiveTrains().forEach(t -> {
                    if (trainViews.stream().noneMatch(v -> v.getTrain() == t)) {
                        TrainView view = new TrainView(t);
                        trainViews.add(view);
                        world.root().getChildren().add(view);
                    }
                });

                // --- Update all TrainViews ---
                trainViews.forEach(TrainView::update);

                // --- Update all StationViews (green/red based on occupancy) ---
                stationViews.forEach(StationView::update);
            }
        }.start();


        stage.setTitle("LRT Simulation");
        stage.setScene(world.scene());
        stage.show();

        InputHandler.setupKeyBindings(world.scene());
        world.scrollPane().setHvalue(0.5);
        world.scrollPane().setVvalue(0.5);
    }
    
    public static void main(String[] args) {
        launch(args);
    }
}
