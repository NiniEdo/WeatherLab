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
     * @param seed  the seed used for terrain generation
     */
    void generate(World world, int seed);
}
