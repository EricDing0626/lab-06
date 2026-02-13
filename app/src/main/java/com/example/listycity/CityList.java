package com.example.listycity;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Maintains a list of city objects.
 *
 * @author CMPUT301
 * @version 1.0
 */
public class CityList {
    /**
     * Creates an empty city list.
     */
    public CityList() {
    }

    /**
     * Internal storage for city objects.
     */
    private final List<City> cities = new ArrayList<>();

    /**
     * Adds a city to the list if it does not already exist.
     *
     * @param city The candidate city to add.
     * @throws IllegalArgumentException If the city already exists in the list.
     */
    public void add(City city) {
        if (cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.add(city);
    }

    /**
     * Returns a sorted list of cities by city name.
     *
     * @return A sorted list of cities.
     */
    public List<City> getCities() {
        List<City> list = new ArrayList<>(cities);
        Collections.sort(list);
        return list;
    }

    /**
     * Returns whether the given city exists in the list.
     *
     * @param city The city to look up.
     * @return True if the city is in the list, false otherwise.
     */
    public boolean hasCity(City city) {
        return cities.contains(city);
    }

    /**
     * Deletes the given city from the list if it exists.
     *
     * @param city The city to delete.
     * @throws IllegalArgumentException If the city is not found.
     */
    public void delete(City city) {
        if (!cities.contains(city)) {
            throw new IllegalArgumentException();
        }
        cities.remove(city);
    }

    /**
     * Returns the number of cities in the list.
     *
     * @return The number of cities.
     */
    public int countCities() {
        return cities.size();
    }
}
