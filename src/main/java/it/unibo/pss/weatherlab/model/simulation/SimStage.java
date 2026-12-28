package it.unibo.pss.weatherlab.model.simulation;

import it.unibo.pss.weatherlab.model.World;

/**
 * Functional interface creating simulation stages.
 */
public interface SimStage {
    /**
     * Runs the simulation stage.
     *
     * @param world the world to run the stage in
     */
    void run(World world);
}
