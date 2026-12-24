package it.unibo.pss.weatherlab.view;

import javafx.scene.canvas.Canvas;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class MainView extends BorderPane {
    private final StackPane stack = new StackPane();
    private final HBox navBar = new HBox();
    private final VBox settings = new VBox();
    private final Canvas map = new Canvas(1024, 1024);


    public MainView() {
        setStyle("-fx-background-color: #ffffff;");
        navBar.setStyle("-fx-background-color: #000000;");
        stack.setStyle("-fx-background-color: #f1f111;");
        stack.getChildren().add(map);
        setCenter(stack);
        map.setStyle("-fx-background-color: #000000;");
        setRight(settings);
        settings.setPrefWidth(250);
        settings.setMinWidth(250);
        setTop(navBar);
        navBar.setPrefHeight(50);
        navBar.setMinHeight(50);
        stack.setMinWidth(0);
    }


}
