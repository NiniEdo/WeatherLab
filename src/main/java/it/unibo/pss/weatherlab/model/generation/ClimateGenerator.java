package it.unibo.pss.weatherlab.model.generation;

import it.unibo.pss.weatherlab.model.World;

public interface ClimateGenerator {
    void generate(World world, int seed);
}