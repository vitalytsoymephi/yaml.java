package org.example;

import org.example.Person;
import java.util.List;

public interface PersonLoader {
    List<Person> loadFromResource(String resourceName);
}