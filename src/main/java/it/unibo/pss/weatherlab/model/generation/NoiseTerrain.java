package it.unibo.pss.weatherlab.model.generation;

import java.util.random.RandomGenerator;

public class NoiseTerrainGeneration {
    private final RandomGenerator rng = RandomGenerator.getDefault();
    private final int seed = rng.nextInt();

    private final FastNoiseLite elevationNoise = new FastNoiseLite(seed);
    private final FastNoiseLite continentalNoise = new FastNoiseLite(seed + 1);

    private final int height = 1024;
    private final int width = 2048;
    private final float[][] continentalMap = new float[height][width];
    private final float[][] finalMap = new float[height][width];

    public static final float SEA_LEVEL = 0.35f;

    private static final float COAST_SMOOTHING = 0.9f;          // (più alto = coste più piatte)
    private static final float ELEVATION_REDISTRIBUTION = 0.5f; // più è alto più viene appiattito

    public NoiseTerrainGeneration() {
        setupNoise();
    }

    private void setupNoise() {
        continentalNoise.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2);
        continentalNoise.SetFrequency(0.001f);
        continentalNoise.SetFractalType(FastNoiseLite.FractalType.FBm);
        continentalNoise.SetFractalOctaves(6);
        continentalNoise.SetFractalGain(0.5f);
        continentalNoise.SetFractalLacunarity(2.0f);

        elevationNoise.SetNoiseType(FastNoiseLite.NoiseType.OpenSimplex2);
        elevationNoise.SetFrequency(0.008f);
        elevationNoise.SetFractalType(FastNoiseLite.FractalType.FBm);
        elevationNoise.SetFractalOctaves(5);
        elevationNoise.SetFractalGain(0.5f);
        elevationNoise.SetFractalLacunarity(2.0f);
    }

    public float[][] getFinalMap() {
        return finalMap;
    }

    private float normalize(float noiseValue) {
        return (noiseValue + 1f) * 0.5f;
    }

    public void generate() {
        for (int h = 0; h < height; h++) {
            for (int w = 0; w < width; w++) {
                float continental = normalize(continentalNoise.GetNoise(h, w));
                continentalMap[h][w] = continental;

                if (continental < SEA_LEVEL) {
                    finalMap[h][w] = continental;
                } else {
                    float elev = normalize(elevationNoise.GetNoise(h, w));

                    //appiattisco verso l'alto (montagne) o verso il basso (pianure)
                    float redistributedElev = (float) Math.pow(elev, ELEVATION_REDISTRIBUTION);

                    //transizione graduale delle coste
                    float inlandFactor = (continental - SEA_LEVEL) / (1f - SEA_LEVEL);
                    inlandFactor = (float) Math.pow(inlandFactor, COAST_SMOOTHING);

                    finalMap[h][w] = SEA_LEVEL + (redistributedElev * inlandFactor * (1f - SEA_LEVEL));
                }
            }
        }
    }
}
