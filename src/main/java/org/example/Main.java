package org.example;

import org.example.PersonLoader;
import org.example.Person;
import org.example.SnakeYamlPersonLoader;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        PersonLoader loader = new SnakeYamlPersonLoader();
        List<Person> people = loader.loadFromResource("person.yaml");

        System.out.println("=== Persons loaded: " + people.size() + " ===");

        int i = 1;
        for (Person p : people) {
            System.out.println(i + ") " + p.name());
            System.out.println("   " + p.address());
            i++;
        }
    }
}