package it.unibo.pss.weatherlab.view;

import it.unibo.pss.weatherlab.model.World;
import javafx.geometry.Pos;
import javafx.scene.canvas.Canvas;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.scene.image.WritableImage;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;


/**
 * Initial view of the program
 * created 3 main components, navbar, map canvas and border setting
 * arrangement for every component (map view, navbar setting)
 */
public class MainView extends BorderPane {
    private final StackPane stack = new StackPane();
    private final HBox navBar = new HBox();
    private final Label navbarTitle = new Label("WeatherLab");
    private final VBox settings = new VBox();
    private final Button buttonExample1 = new Button("Example");
    private final Slider sliderExample = new Slider(0,100,0);
    private final Label labelExample = new Label("This is a test for this label");
    private final Canvas map = new Canvas(World.WORLD_WIDTH, World.WORLD_HEIGHT);
    private final WritableImage image = new WritableImage(World.WORLD_WIDTH, World.WORLD_HEIGHT);


    /**
     * Build the project components
     * give them misure and color
     * made the hierarchy
     */
    public MainView() {
        setStyle("-fx-background-color: gray;");
        navBar.setStyle("-fx-background-color: gray;");
        navBar.setPrefHeight(30);
        navBar.setMinHeight(30);
        navBar.setAlignment(Pos.CENTER);
        navBar.getChildren().add(navbarTitle);
        setTop(navBar);


        stack.setStyle("-fx-background-color: white;");
        stack.getChildren().add(map);
        stack.setMinWidth(0);
        stack.setMinHeight(0);
        setCenter(stack);


        settings.setPrefWidth(250);
        settings.setMinWidth(250);
        settings.getChildren().add(labelExample);
        settings.getChildren().add(buttonExample1);
        settings.getChildren().add(sliderExample);
        setRight(settings);


    }


    /**
     * Show The World
     */
    public void showWorld(final World world){
        if (world == null){
            return;
        }

    }
    /**
     * Predisposition for when the button is clicked
     */
    public void onSettingsButtonClicked() {
    }

    /**
     * predisposition for getting sliderValue
     */
    public double getSliderValue() {
        return sliderExample.getValue();
    }
}
