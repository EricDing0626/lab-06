package com.example.listycity;

import java.util.Objects;

/**
 * Represents a city with a name and province.
 *
 * @author CMPUT301
 * @version 1.0
 */
public class City implements Comparable<City> {
    /**
     * The city name.
     */
    private final String city;

    /**
     * The province name.
     */
    private final String province;

    /**
     * Creates a city with the given name and province.
     *
     * @param city The city name.
     * @param province The province name.
     */
    public City(String city, String province) {
        this.city = city;
        this.province = province;
    }

    /**
     * Returns the city name.
     *
     * @return The city name.
     */
    public String getCityName() {
        return city;
    }

    /**
     * Returns the province name.
     *
     * @return The province name.
     */
    public String getProvinceName() {
        return province;
    }

    /**
     * Compares cities by their city names in lexicographic order.
     *
     * @param other The other city to compare to.
     * @return A negative, zero, or positive value if this city name is less than,
     *         equal to, or greater than the other city name.
     */
    @Override
    public int compareTo(City other) {
        return this.city.compareTo(other.getCityName());
    }

    /**
     * Returns whether this city is equal to another object.
     *
     * @param obj The object to compare to.
     * @return True if the object is a City with the same city and province.
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof City)) {
            return false;
        }
        City other = (City) obj;
        return Objects.equals(city, other.city) && Objects.equals(province, other.province);
    }

    /**
     * Returns the hash code for this city.
     *
     * @return The hash code.
     */
    @Override
    public int hashCode() {
        return Objects.hash(city, province);
    }
}
