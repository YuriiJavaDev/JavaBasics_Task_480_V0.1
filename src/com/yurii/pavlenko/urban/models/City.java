package com.yurii.pavlenko.urban.models;

import java.util.Objects;

/**
 * Represents a city with population-based ranking and identity logic.
 */
public class City implements Comparable<City> {
    private final String cityName;
    private final int cityPopulation;

    public City(String cityName, int cityPopulation) {
        this.cityName = cityName;
        this.cityPopulation = cityPopulation;
    }

    /**
     * Compares cities by population for natural ordering (ascending).
     */
    @Override
    public int compareTo(City other) {
        return Integer.compare(this.cityPopulation, other.cityPopulation);
    }

    /**
     * Checks logical equality based on both name and population.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        City city = (City) o;
        return cityPopulation == city.cityPopulation &&
                Objects.equals(cityName, city.cityName);
    }

    /**
     * Generates hash code consistent with equals.
     */
    @Override
    public int hashCode() {
        return Objects.hash(cityName, cityPopulation);
    }

    @Override
    public String toString() {
        return cityName + " (Pop: " + cityPopulation + ")";
    }
}