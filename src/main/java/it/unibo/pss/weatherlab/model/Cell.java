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
    public static final int MAX_PRESSURE_HPA = 1060;
    public static final int MIN_PRESSURE_HPA = 950;
    public static final int MAX_TEMPERATURE_CELSIUS = 90;
    public static final int MIN_TEMPERATURE_CELSIUS = -20;
    public static final int MAX_PERCENTAGE = 100;
    public static final int MIN_PERCENTAGE = 0;
    public static final float MAX_ALTITUDE = 1;
    public static final float MIN_ALTITUDE = 0;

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
     * @param altitude    the cell's altitude
     * @param temperature the air temperature
     * @param pressure    the atmospheric pressure
     * @param humidity    the relative humidity
     * @param lightLevel  the light intensity
     * @param cloud       the cloud coverage
     * @param wind        the wind vector
     * @param isRaining   whether it is raining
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
     * @param altitude    the cell's altitude
     * @param terrainType the type of terrain
     */
    public Cell(final float altitude, final TerrainType terrainType) {
        setAltitude(altitude);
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
        if (altitude > MAX_ALTITUDE) {
            throw new IllegalArgumentException("Altitude exceeded max value, altitude: "
                    + altitude + " max altitude: " + MAX_ALTITUDE);
        }
        if (temperature < MIN_ALTITUDE) {
            throw new IllegalArgumentException("Altitude lower than min value, altitude: "
                    + altitude + " min altitude: " + MIN_ALTITUDE);
        }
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
        if (temperature > MAX_TEMPERATURE_CELSIUS) {
            throw new IllegalArgumentException("Temperature exceeded max value, temperature: "
                    + temperature + " max temperature: " + MAX_TEMPERATURE_CELSIUS);
        }
        if (temperature < MIN_TEMPERATURE_CELSIUS) {
            throw new IllegalArgumentException("Temperature lower than min value, temperature: "
                    + temperature + " min temperature: " + MIN_TEMPERATURE_CELSIUS);
        }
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
        if (pressure > MAX_PRESSURE_HPA) {
            throw new IllegalArgumentException("Pressure exceeded max value, pressure: "
                    + pressure + " max pressure: " + MAX_PRESSURE_HPA);
        }
        if (pressure < MIN_PRESSURE_HPA) {
            throw new IllegalArgumentException("Pressure lower than min value, pressure: "
                    + pressure + " min pressure: " + MIN_PRESSURE_HPA);
        }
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
        if (humidity > MAX_PERCENTAGE) {
            throw new IllegalArgumentException("Humidity exceeded " + MAX_PERCENTAGE + "%");
        }
        if (humidity < MIN_PERCENTAGE) {
            throw new IllegalArgumentException("Humidity lower than " + MIN_PERCENTAGE + "%");
        }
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
        if (lightLevel > MAX_PERCENTAGE) {
            throw new IllegalArgumentException("LightLevel exceeded " + MAX_PERCENTAGE + "%");
        }
        if (lightLevel < MIN_PERCENTAGE) {
            throw new IllegalArgumentException("LightLevel lower than " + MIN_PERCENTAGE + "%");
        }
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
        if (cloud > MAX_PERCENTAGE) {
            throw new IllegalArgumentException("Cloud exceeded " + MAX_PERCENTAGE + "%");
        }
        if (cloud < MIN_PERCENTAGE) {
            throw new IllegalArgumentException("Cloud lower than " + MIN_PERCENTAGE + "%");
        }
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
