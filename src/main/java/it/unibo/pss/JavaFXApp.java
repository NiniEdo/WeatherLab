package it.unibo.pss;

import it.unibo.pss.weatherlab.model.World;
import it.unibo.pss.weatherlab.model.generation.NoiseTerrain;
import it.unibo.pss.weatherlab.view.MainView;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Sample JavaFX application.
 */
public final class JavaFXApp extends Application {

    @Override
    public void start(final Stage primaryStage) {
        final MainView view = new MainView();

        //TODO: da spostare
        final World world = new World(487238482);
        final NoiseTerrain nt = new NoiseTerrain();
        nt.generate(world);
        view.showWorld(world);

        primaryStage.setScene(new Scene(view, 1024, 768));
        primaryStage.setTitle("WeatherLab");
        primaryStage.setResizable(true);
        primaryStage.setFullScreen(true);
        primaryStage.show();
    }

    /**
     * Entry point's class.
     */
    public static final class Main {
        private Main() {
            // the constructor will never be called directly.
        }

        /**
         * Program's entry point.
         *
         * @param args ignored
         */
        public static void main(final String... args) {
            launch(JavaFXApp.class, args);
            /*
            The following line raises: Error: class it.unibo.samplejavafx.JavaFXApp$Main
            is not a subclass of javafx.application.Application
            Because if you do not provide the Application subclass to launch() it will consider the enclosing class)
            */
            // JavaFXApp.launch(args);
            // Whereas the following would do just fine:
            // JavaFXApp.run(args)
        }
    }
}
