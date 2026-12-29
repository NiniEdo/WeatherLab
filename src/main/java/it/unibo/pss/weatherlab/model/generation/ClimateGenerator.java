package it.unibo.pss.weatherlab.model.generation;

import it.unibo.pss.weatherlab.model.World;

/**
 * Functional interface for generating the initial climate of a world.
 */
@FunctionalInterface
public interface ClimateGenerator {
    /**
     * Initializes the climatic properties of every cell using the world's seed.
     * The terrain must already be generated.
     *
     * @param world the world to initialize
     */
    void generate(World world);
}


