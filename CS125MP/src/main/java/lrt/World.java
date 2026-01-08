package lrt;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.Pane;

public record World(Group root, Pane pane, ScrollPane scrollPane, Scene scene) {}
