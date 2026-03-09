package org.example;

import org.example.PersonLoader;
import org.example.Address;
import org.example.Person;
import org.yaml.snakeyaml.Yaml;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class SnakeYamlPersonLoader implements PersonLoader {

    @Override
    public List<Person> loadFromResource(String resourceName) {
        try (InputStream is = Thread.currentThread()
                .getContextClassLoader()
                .getResourceAsStream(resourceName)) {

            if (is == null) {
                throw new IllegalStateException("Resource not found: " + resourceName +
                        ". Проверь путь: src/main/resources/" + resourceName);
            }

            Yaml yaml = new Yaml();
            Map<String, Object> root = yaml.load(is);

            List<Map<String, Object>> personsList = castList(root.get("persons"));
            if (personsList == null) {
                throw new IllegalStateException("Key 'persons' not found in YAML. Проверь, что в YAML есть верхний ключ persons:");
            }

            List<Person> result = new ArrayList<>();

            for (Map<String, Object> p : personsList) {
                String name = (String) p.get("name");

                Map<String, Object> addressMap = castMap(p.get("address"));
                String country = (String) addressMap.get("country");
                String city = (String) addressMap.get("city");
                String street = (String) addressMap.get("street");
                String zip = (String) addressMap.get("zip");

                result.add(new Person(name, new Address(country, city, street, zip)));
            }

            return result;

        } catch (Exception e) {
            throw new RuntimeException("Failed to load YAML resource: " + resourceName, e);
        }
    }

    @SuppressWarnings("unchecked")
    private static Map<String, Object> castMap(Object obj) {
        return (Map<String, Object>) obj;
    }

    @SuppressWarnings("unchecked")
    private static List<Map<String, Object>> castList(Object obj) {
        return (List<Map<String, Object>>) obj;
    }
}