package it.unibo.pss.weatherlab.model.generation;

import it.unibo.pss.weatherlab.model.TerrainType;
import it.unibo.pss.weatherlab.model.World;
import it.unibo.pss.weatherlab.model.Cell;

/**
 * Generates procedural terrain maps using FastNoiseLite.
 * The terrain generation algorithm combines multiple noise steps
 * to generate an accurate game map with land, sea, and different altitudes
 */
public final class NoiseTerrain implements TerrainGenerator {

    /**
     * Smoothens coasts elevation.
     */
    private static final float COAST_SMOOTHING = 0.9f;
    /**
     * flatten worlds: pushes the values towards the top and bottom, so it creates bigger planes.
     */
    private static final float ELEVATION_REDISTRIBUTION = 0.5f;
    private static final float CONTINENTAL_FREQUENCY = 0.001f;
    private static final int CONTINENTAL_OCTAVES = 6;
    private static final float ELEVATION_FREQUENCY = 0.008f;
    private static final int ELEVATION_OCTAVES = 5;

    private final FastNoiseLite elevationNoise = new FastNoiseLite();
    private final FastNoiseLite continentalNoise = new FastNoiseLite();

    /**
     * Creates a new NoiseTerrain instance and initializes the noise generator parameters.
     */
    public NoiseTerrain() {
        setupNoise();
    }

    private void setupNoise() {
        continentalNoise.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2);
        continentalNoise.SetFrequency(CONTINENTAL_FREQUENCY);
        continentalNoise.SetFractalType(FastNoiseLite.FractalType.FBm);
        continentalNoise.SetFractalOctaves(CONTINENTAL_OCTAVES);
        continentalNoise.SetFractalGain(0.5f);
        continentalNoise.SetFractalLacunarity(2.0f);

        elevationNoise.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2);
        elevationNoise.SetFrequency(ELEVATION_FREQUENCY);
        elevationNoise.SetFractalType(FastNoiseLite.FractalType.FBm);
        elevationNoise.SetFractalOctaves(ELEVATION_OCTAVES);
        elevationNoise.SetFractalGain(0.5f);
        elevationNoise.SetFractalLacunarity(2.0f);
    }

    private float normalize(final float noiseValue) {
        return (noiseValue + 1f) * 0.5f;
    }


    /**
     * The algorithm generates the world combining the following steps:
     * continental noise: generates seas and lands
     * elevation noise: generates mountains, planes ecc...
     *
     * <p>
     * Elevation values are redistributed and adjusted according to
     * the distance from the coastline, producing smoother transitions
     * between coastal and inland areas.
     *
     * @param world the world that will be populated with the map
     * @param seed  the seed of the random generation
     */
    @Override
    public void generate(final World world, final int seed) {
        continentalNoise.SetSeed(seed);
        elevationNoise.SetSeed(seed + 1);

        final Cell[][] finalMap = new Cell[World.WORLD_HEIGHT][World.WORLD_WIDTH];

        for (int h = 0; h < World.WORLD_HEIGHT; h++) {
            for (int w = 0; w < World.WORLD_WIDTH; w++) {
                final float continental = normalize(continentalNoise.GetNoise(h, w));

                if (continental < World.SEA_LEVEL) {
                    finalMap[h][w] = new Cell(continental, TerrainType.WATERBODY);
                } else {
                    final float elev = normalize(elevationNoise.GetNoise(h, w));
                    final float redistributedElev = (float) Math.pow(elev, ELEVATION_REDISTRIBUTION);
                    float inlandFactor = (continental - World.SEA_LEVEL) / (1f - World.SEA_LEVEL);
                    inlandFactor = (float) Math.pow(inlandFactor, COAST_SMOOTHING);
                    final float finalElev = World.SEA_LEVEL + (redistributedElev * inlandFactor * (1f - World.SEA_LEVEL));
                    finalMap[h][w] = new Cell(finalElev, TerrainType.LAND);
                }
            }
        }
        world.setWorldMatrix(finalMap);
    }
}
