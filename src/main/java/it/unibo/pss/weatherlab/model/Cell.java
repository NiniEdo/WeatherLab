package it.unibo.pss.weatherlab.model;

import org.joml.Vector2d;

/**
 * Represents a single cell of the weather simulation grid.
 *
 * <p>
 * Each cell stores geographical and meteorological information,
 * including altitude, temperature, atmospheric pressure, humidity,
 * light level, cloud coverage, wind and precipitation.
 * It also stores the terrain type associated with the cell.
 */
public final class Cell {
    private float altitude;
    private float temperature;
    private float pressure;
    private float humidity;
    private float lightLevel;
    private float cloud;
    private Vector2d wind;
    private boolean isRaining;
    private TerrainType terrainType;

    /**
     * Creates a cell with the specified geographical and meteorological
     * properties.
     *
     * @param altitude the cell's altitude
     * @param temperature the air temperature
     * @param pressure the atmospheric pressure
     * @param humidity the relative humidity
     * @param lightLevel the light intensity
     * @param cloud the cloud coverage
     * @param wind the wind vector
     * @param isRaining whether it is raining
     * @param terrainType the type of terrain
     */
    public Cell(final float altitude, final float temperature, final float pressure,
                final float humidity, final float lightLevel, final float cloud,
                final Vector2d wind, final boolean isRaining, final TerrainType terrainType) {
        this.altitude = altitude;
        this.temperature = temperature;
        this.pressure = pressure;
        this.humidity = humidity;
        this.lightLevel = lightLevel;
        this.cloud = cloud;
        this.wind = wind;
        this.isRaining = isRaining;
        this.terrainType = terrainType;
    }

    /**
     * Creates a cell with only its geographical properties initialized.
     *
     * @param altitude the cell's altitude
     * @param terrainType the type of terrain
     */
    public Cell(final float altitude, final TerrainType terrainType) {
        this.altitude = altitude;
        this.terrainType = terrainType;
    }

    /**
     * Returns the cell's altitude.
     *
     * @return the altitude
     */
    public float getAltitude() {
        return altitude;
    }

    /**
     * Sets the cell's altitude.
     *
     * @param altitude the new altitude
     */
    public void setAltitude(final float altitude) {
        this.altitude = altitude;
    }

    /**
     * Returns the air temperature.
     *
     * @return the temperature
     */
    public float getTemperature() {
        return temperature;
    }

    /**
     * Sets the air temperature.
     *
     * @param temperature the new temperature
     */
    public void setTemperature(final float temperature) {
        this.temperature = temperature;
    }

    /**
     * Returns the atmospheric pressure.
     *
     * @return the atmospheric pressure
     */
    public float getPressure() {
        return pressure;
    }

    /**
     * Sets the atmospheric pressure.
     *
     * @param pressure the new atmospheric pressure
     */
    public void setPressure(final float pressure) {
        this.pressure = pressure;
    }

    /**
     * Returns the relative humidity.
     *
     * @return the relative humidity
     */
    public float getHumidity() {
        return humidity;
    }

    /**
     * Sets the relative humidity.
     *
     * @param humidity the new relative humidity
     */
    public void setHumidity(final float humidity) {
        this.humidity = humidity;
    }

    /**
     * Returns the light intensity.
     *
     * @return the light level
     */
    public float getLightLevel() {
        return lightLevel;
    }

    /**
     * Sets the light intensity.
     *
     * @param lightLevel the new light level
     */
    public void setLightLevel(final float lightLevel) {
        this.lightLevel = lightLevel;
    }

    /**
     * Returns the cloud coverage.
     *
     * @return the cloud coverage
     */
    public float getCloud() {
        return cloud;
    }

    /**
     * Sets the cloud coverage.
     *
     * @param cloud the new cloud coverage
     */
    public void setCloud(final float cloud) {
        this.cloud = cloud;
    }

    /**
     * Returns the wind vector.
     *
     * @return the wind vector
     */
    public Vector2d getWind() {
        return wind;
    }

    /**
     * Sets the wind vector.
     *
     * @param wind the new wind vector
     */
    public void setWind(final Vector2d wind) {
        this.wind = wind;
    }

    /**
     * Checks whether it is raining in the cell.
     *
     * @return true if it is raining, false otherwise
     */
    public boolean isRaining() {
        return isRaining;
    }

    /**
     * Sets the precipitation state.
     *
     * @param raining true if it is raining, false otherwise
     */
    public void setRaining(final boolean raining) {
        isRaining = raining;
    }

    /**
     * Returns the terrain type.
     *
     * @return the terrain type
     */
    public TerrainType getTerrainType() {
        return terrainType;
    }

    /**
     * Sets the terrain type.
     *
     * @param terrainType the new terrain type
     */
    public void setTerrainType(final TerrainType terrainType) {
        this.terrainType = terrainType;
    }
}
