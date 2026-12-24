package it.unibo.pss.weatherlab.model.simulation;

import it.unibo.pss.weatherlab.model.World;

import java.util.ArrayList;
import java.util.List;

/**
 * Class that manages the simulation execution pipeline.
 *
 * <p>
 * Maintains the ordered list of simulation stages and controls the execution state
 * (pause status and simulation speed).
 */
public final class Pipeline {
    private static final List<SimStage> SIM_STAGES = new ArrayList<SimStage>() {
        //TODO: add stages in the correct order
    };

    private static float simulationSpeed = 1f;
    private static boolean isPaused;

    /**
     * Private constructor to prevent instantiation.
     */
    private Pipeline() {
    }

    /**
     * Checks whether the simulation is currently paused.
     *
     * @return {@code true} if the simulation is paused, {@code false} otherwise
     */
    public static boolean isPaused() {
        return isPaused;
    }

    /**
     * Sets the pause state of the simulation.
     *
     * @param paused {@code true} to pause the simulation, {@code false} to resume it
     */
    public static void setPaused(final boolean paused) {
        isPaused = paused;
    }

    /**
     * Returns the current simulation speed multiplier.
     *
     * @return the simulation speed (e.g., {@code 1.0f} for normal speed)
     */
    public static float getSimulationSpeed() {
        return simulationSpeed;
    }

    /**
     * Sets the simulation speed multiplier.
     *
     * @param simulationSpeed the new simulation speed factor
     */
    public static void setSimulationSpeed(final float simulationSpeed) {
        Pipeline.simulationSpeed = simulationSpeed;
    }

    /**
     * Executes a single simulation tick on the specified {@link World} and advances it's time.
     *
     * <p>
     * If the simulation is not paused, all stages registered in the pipeline
     * are executed in order.
     *
     * @param world the world on which to run the simulation stages
     */
    public static void tick(final World world) {
        for (final SimStage stage : SIM_STAGES) {
            if (!isPaused) { //TODO: handle simulation speed (20 ticks per second)
                stage.run(world);
            }
            world.tickTime();
        }
    }
}
