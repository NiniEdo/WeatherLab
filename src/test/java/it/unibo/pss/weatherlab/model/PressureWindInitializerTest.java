package it.unibo.pss.weatherlab.model;

import it.unibo.pss.weatherlab.model.generation.NoiseTerrain;
import it.unibo.pss.weatherlab.model.generation.PressureWindInitializer;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

class PressureWindInitializerTest {

    private static final float MIN_PRESSURE = 993;
    private static final float MAX_PRESSURE = 1033;
    private static final float MAX_NEIGHBOR_DIFFERENCE = 1;
    private static final long SEED = 48;
    private static final long OTHER_SEED = 25;

    private static World createWorld(final long seed) {
        final World world = new World(seed);
        new NoiseTerrain().generate(world, Long.hashCode(seed));
        new PressureWindInitializer().initialize(world);
        return world;
    }

    private static boolean samePressure(final Cell[][] world1, final Cell[][] world2) {
        for (int i = 0; i < world1.length; i++) {
            for (int j = 0; j < world1[i].length; j++) {
                if (world1[i][j].getPressure() != world2[i][j].getPressure()) {
                    return false;
                }
            }
        }
        return true;
    }

    @Test
    void pressureIsInitialized() {
        final Cell[][] map = createWorld(SEED).getWorldMatrix();

        for (final Cell[] row : map) {

            for (final Cell cell : row) {

                final float pressure = cell.getPressure();
                assertTrue(pressure >= MIN_PRESSURE && pressure <= MAX_PRESSURE);
            }

        }

    }

    @Test
    void sameSeedProducesSamePressureMap() {
        final Cell[][] mapWorld1 = createWorld(SEED).getWorldMatrix();
        final Cell[][] mapWorld2 = createWorld(SEED).getWorldMatrix();

        assertTrue(samePressure(mapWorld1, mapWorld2),
                "Same seed should produce the same pressure map");
    }

    @Test
    void differentSeedsProduceDifferentPressureMap() {
        final Cell[][] mapWorld1 = createWorld(SEED).getWorldMatrix();
        final Cell[][] mapWorld2 = createWorld(OTHER_SEED).getWorldMatrix();

        assertFalse(samePressure(mapWorld1, mapWorld2),
                "Different seeds should produce different pressure maps");
    }

    @Test
    void pressureIsSpatiallyCoherent() {
        final Cell[][] map = createWorld(SEED).getWorldMatrix();

        for (int i = 0; i < map.length - 1; i++) {
            for (int j = 0; j < map[i].length - 1; j++) {
                final float current = map[i][j].getPressure();
                assertTrue(Math.abs(map[i][j + 1].getPressure() - current) <= MAX_NEIGHBOR_DIFFERENCE);
                assertTrue(Math.abs(map[i + 1][j].getPressure() - current) <= MAX_NEIGHBOR_DIFFERENCE);
            }
        }
    }
}
