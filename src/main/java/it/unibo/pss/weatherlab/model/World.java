package it.unibo.pss.weatherlab.model;

/**
 * World map representation, contains all the information about the world map and the cells
 * that it is composed of.
 */
public final class World {
    /**
     * Indicates the sea level, the range can go from 0 to 1.
     */
    public static final float SEA_LEVEL = 0.35f;
    public static final int DAY_DURATION_IN_TICKS = 24_000;
    public static final int WORLD_WIDTH = 1024;
    public static final int WORLD_HEIGHT = 1024;
    private Cell[][] wordMatrix = new Cell[WORLD_HEIGHT][WORLD_WIDTH];
    private int time;
    private final long worldSeed;

    /**
     * Creates a new world with the specified seed.
     *
     * @param worldSeed the seed used to initialize the world
     */
    public World(final long worldSeed) {
        this.worldSeed = worldSeed;
    }

    /**
     * Returns a shallow copy of the internal cells array.
     * The array structure is copied, but the Cell objects are shared
     * between the original array and the returned copy.
     *
     * @return a shallow copy of the cells array
     */
    public Cell[][] getWorldMatrix() {
        final Cell[][] copy = new Cell[wordMatrix.length][];

        for (int i = 0; i < wordMatrix.length; i++) {
            copy[i] = wordMatrix[i].clone();
        }

        return copy;
    }

    /**
     * Sets the internal cells array using a shallow copy of the provided array.
     * The array structure is copied to prevent external modifications from
     * affecting the internal array. However, the Cell objects are not cloned.
     *
     * @param cells the array of cells to set
     */
    public void setWorldMatrix(final Cell[][] cells) {
        final Cell[][] copy = new Cell[cells.length][];

        for (int i = 0; i < cells.length; i++) {
            copy[i] = cells[i].clone();
        }

        this.wordMatrix = copy;
    }

    /**
     * @return the current simulation time in ticks
     */
    public int getTime() {
        return time;
    }

    /**
     * advances the current simulation day time, if the day reaches the end (DAY_DURATION_IN_TICKS) it starts again from 0.
     */
    public void tickTime() {
        this.time = (this.time + 1) % DAY_DURATION_IN_TICKS;
    }

    /**
     * @return the world's seed
     */
    public long getWorldSeed() {
        return worldSeed;
    }
}
