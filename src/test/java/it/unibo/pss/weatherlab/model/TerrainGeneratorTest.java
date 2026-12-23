package it.unibo.pss.weatherlab.model;

import it.unibo.pss.weatherlab.model.generation.NoiseTerrain;
import it.unibo.pss.weatherlab.model.generation.TerrainGenerator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.concurrent.ThreadLocalRandom;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TerrainGeneratorTest {

    private static final int GENERATION_PARAMETER = 42;
    private static final float ALTITUDE_DELTA = 0.0001f;

    private TerrainGenerator generator;
    private World world;
    private final long seed = ThreadLocalRandom.current().nextLong();

    @BeforeEach
    void setUp() {
        generator = new NoiseTerrain();
        world = new World(seed);
    }

    @Test
    void testGeneratedMapHasCorrectDimensions() {
        generator.generate(world, GENERATION_PARAMETER);

        final Cell[][] map = world.getWorldMatrix();

        assertNotNull(map);
        assertEquals(World.WORLD_HEIGHT, map.length);
        assertEquals(World.WORLD_WIDTH, map[0].length);
    }

    @Test
    void testAllCellsAreInitialized() {
        generator.generate(world, GENERATION_PARAMETER);

        final Cell[][] map = world.getWorldMatrix();

        for (int h = 0; h < World.WORLD_HEIGHT; h++) {
            for (int w = 0; w < World.WORLD_WIDTH; w++) {
                assertNotNull(map[h][w],
                        "Cell at [" + h + "][" + w + "] should not be null");
            }
        }
    }

    @Test
    void testAllCellsHaveValidTerrainType() {
        generator.generate(world, GENERATION_PARAMETER);

        final Cell[][] map = world.getWorldMatrix();

        for (final Cell[] row : map) {
            for (final Cell cell : row) {
                assertNotNull(cell.getTerrainType());
                assertTrue(
                        cell.getTerrainType() == TerrainType.LAND
                                || cell.getTerrainType() == TerrainType.WATERBODY
                );
            }
        }
    }

    @Test
    void testLandCellsHaveAltitudeAtOrAboveSeaLevel() {
        generator.generate(world, GENERATION_PARAMETER);

        final Cell[][] map = world.getWorldMatrix();

        for (final Cell[] row : map) {
            for (final Cell cell : row) {
                if (cell.getTerrainType() == TerrainType.LAND) {
                    assertTrue(cell.getAltitude() >= World.SEA_LEVEL);
                    assertTrue(cell.getAltitude() <= 1f);
                }
            }
        }
    }

    @Test
    void testSameSeedProducesSameMap() {
        final World firstWorld = new World(seed);
        final World secondWorld = new World(seed);

        generator.generate(firstWorld, GENERATION_PARAMETER);
        generator.generate(secondWorld, GENERATION_PARAMETER);

        final Cell[][] firstMap = firstWorld.getWorldMatrix();
        final Cell[][] secondMap = secondWorld.getWorldMatrix();

        for (int h = 0; h < World.WORLD_HEIGHT; h++) {
            for (int w = 0; w < World.WORLD_WIDTH; w++) {
                assertEquals(
                        firstMap[h][w].getAltitude(),
                        secondMap[h][w].getAltitude(),
                        ALTITUDE_DELTA
                );

                assertEquals(
                        firstMap[h][w].getTerrainType(),
                        secondMap[h][w].getTerrainType()
                );
            }
        }
    }
}
