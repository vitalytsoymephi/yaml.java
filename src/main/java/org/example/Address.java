package org.example;

public class Address {
    private final String country;
    private final String city;
    private final String street;
    private final String zip;

    public Address(String country, String city, String street, String zip) {
        this.country = country;
        this.city = city;
        this.street = street;
        this.zip = zip;
    }

    public String country() { return country; }
    public String city() { return city; }
    public String street() { return street; }
    public String zip() { return zip; }

    @Override
    public String toString() {
        return street + ", " + city + ", " + zip + ", " + country;
    }
}