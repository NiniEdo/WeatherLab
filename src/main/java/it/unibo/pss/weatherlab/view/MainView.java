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
import it.unibo.pss.weatherlab.model.Cell;
import it.unibo.pss.weatherlab.model.TerrainType;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.PixelWriter;
import javafx.scene.paint.Color;

/**
 * Initial view of the program
 * created 3 main components, navbar, map canvas and border setting
 * arrangement for every component (map view, navbar setting).
 */
public class MainView extends BorderPane {
    private static final int PIXEL_SIZE = 3; // alza per pixel più grossi

    private static final Color DEEP_WATER = Color.web("#002f6c");
    private static final Color SHALLOW_WATER = Color.web("#0066aa");
    private static final Color LOWLAND = Color.web("#2e7d32");
    private static final Color PLAIN = Color.web("#7cb342");
    private static final Color MOUNTAIN = Color.web("#8d6e63");
    private static final Color SNOW = Color.web("#eeeeee");
    private static final float LOWLAND_LEVEL = 0.3f;
    private static final float PLAINS_LEVEL = 0.5f;
    private static final float MOUNTAIN_LEVEL = 0.7f;

    private final VBox settings = new VBox();
    private final Button buttonExample1 = new Button("Example");
    private final Slider sliderExample = new Slider(0, 100, 0);
    private final Label labelExample = new Label("This is a test for this label");
    private final Canvas map = new Canvas(World.WORLD_WIDTH, World.WORLD_HEIGHT);
    private final WritableImage image = new WritableImage(World.WORLD_WIDTH, World.WORLD_HEIGHT);

    /**
     * Build the project components
     * give them misure and color
     * made the hierarchy.
     */
    public MainView() {
        final HBox navBar = new HBox();
        final Label navBarTitle = new Label("WeatherLab");
        final StackPane stack = new StackPane();

        setStyle("-fx-background-color: gray;");
        navBar.setStyle("-fx-background-color: gray;");
        navBar.setPrefHeight(30);
        navBar.setMinHeight(30);
        navBar.setAlignment(Pos.CENTER);
        navBar.getChildren().add(navBarTitle);
        setTop(navBar);

        stack.setStyle("-fx-background-color: white;");
        stack.getChildren().add(map);
        stack.setMinWidth(0);
        stack.setMinHeight(0);
        setCenter(stack);

        map.widthProperty().bind(stack.widthProperty());
        map.heightProperty().bind(stack.heightProperty());
        map.widthProperty().addListener(obs -> drawMap());
        map.heightProperty().addListener(obs -> drawMap());

        settings.setPrefWidth(180);
        settings.setMinWidth(180);
        settings.getChildren().add(labelExample);
        settings.getChildren().add(buttonExample1);
        settings.getChildren().add(sliderExample);
        setRight(settings);
    }

    /**
     * Reads the world cell grid and paints it on screen.
     *
     * @param world to display
     */
    public void showWorld(final World world) {
        if (world == null) {
            return;
        }
        final Cell[][] cells = world.getWorldMatrix();
        final PixelWriter writer = image.getPixelWriter();

        for (int h = 0; h < World.WORLD_HEIGHT; h++) {
            for (int w = 0; w < World.WORLD_WIDTH; w++) {
                writer.setColor(w, h, colorOf(cells[h - h % PIXEL_SIZE][w - w % PIXEL_SIZE]));
            }
        }
        drawMap();
    }

    /**
     * decides the colour of the cell.
     *
     * @param cell the cell of which to determine the color
     * @return the color of the cell
     */
    private Color colorOf(final Cell cell) {
        final double altitude = cell.getAltitude();

        if (cell.getTerrainType() == TerrainType.WATERBODY) {
            return DEEP_WATER.interpolate(SHALLOW_WATER, altitude / World.SEA_LEVEL);
        }
        final double t = (altitude - World.SEA_LEVEL) / (1 - World.SEA_LEVEL);
        if (t < LOWLAND_LEVEL) {
            return LOWLAND;
        }
        if (t < PLAINS_LEVEL) {
            return PLAIN;
        }
        if (t < MOUNTAIN_LEVEL) {
            return MOUNTAIN;
        }
        return SNOW;
    }

    /**
     * Handles the rendering of the map on screen.
     */
    private void drawMap() {
        final GraphicsContext gc = map.getGraphicsContext2D();
        gc.clearRect(0, 0, map.getWidth(), map.getHeight());
        gc.setImageSmoothing(false);

        final double scale = Math.min(map.getWidth() / image.getWidth(),
                map.getHeight() / image.getHeight());
        final double width = image.getWidth() * scale;
        final double height = image.getHeight() * scale;
        gc.drawImage(image, (map.getWidth() - width) / 2, (map.getHeight() - height) / 2,
                width, height);
    }

    /**
     * Predisposition for when the button is clicked.
     */
    public void onSettingsButtonClicked() {
    }

    /**
     * predisposition for getting sliderValue.
     *
     * @return slider value
     */
    public double getSliderValue() {
        return sliderExample.getValue();
    }
}
