package com.example.hellome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonUtilTest {

    public static class Person {
        public String id;
        public String name;

        // default constructor for Jackson
        public Person() {}

        public Person(String id, String name) {
            this.id = id;
            this.name = name;
        }
    }

    @Test
    public void serializeAndDeserialize_roundTrip() {
        Person p = new Person("1", "Alice");
        String json = JsonUtil.toJson(p);
        Person parsed = JsonUtil.fromJson(json, Person.class);

        assertEquals("1", parsed.id);
        assertEquals("Alice", parsed.name);
    }
}
