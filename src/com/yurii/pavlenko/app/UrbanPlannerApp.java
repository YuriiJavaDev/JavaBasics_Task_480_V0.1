package com.yurii.pavlenko.app;

import com.yurii.pavlenko.urban.models.City;
import java.util.TreeSet;

/**
 * Application to verify that TreeSet correctly handles city uniqueness and order.
 */
public class UrbanPlannerApp {

    public static void main(String[] args) {
        // Create two logically identical City objects
        City city1 = new City("Springfield", 100000);
        City city2 = new City("Springfield", 100000);

        // TreeSet uses compareTo to find duplicates and determine order
        TreeSet<City> cityRegistry = new TreeSet<>();
        cityRegistry.add(city1);
        cityRegistry.add(city2);

        // Context-aware output
        System.out.println("Total unique cities in registry: " + cityRegistry.size());
    }
}