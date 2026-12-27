package it.unibo.pss.weatherlab.model.generation;

import it.unibo.pss.weatherlab.model.World;

/**
 * Functional interface for generating terrain in a world.
 */
@FunctionalInterface
public interface TerrainGenerator {
    /**
     * Generates terrain in the specified world using the given seed.
     *
     * @param world the world to generate terrain in
     */
    void generate(World world);
}
