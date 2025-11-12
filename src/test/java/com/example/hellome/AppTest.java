package com.example.hellome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AppTest {

    @Test
    public void greet_withName_returnsGreeting() {
        assertEquals("Hello, Alice!", App.greet("Alice"));
    }

    @Test
    public void greet_nullOrEmpty_returnsDefault() {
        assertEquals("Hello, world!", App.greet(null));
        assertEquals("Hello, world!", App.greet(""));
    }
}
