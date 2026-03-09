package org.example;

public class Person {
    private final String name;
    private final Address address;

    public Person(String name, Address address) {
        this.name = name;
        this.address = address;
    }

    public String name() { return name; }
    public Address address() { return address; }

    @Override
    public String toString() {
        return "Person{name='" + name + "', address=" + address + "}";
    }
}