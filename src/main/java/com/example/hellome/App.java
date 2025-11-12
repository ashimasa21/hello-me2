package com.example.hellome;

public class App {
    public static void main(String[] args) {
        System.out.println("Hello, Java project (hello-me2)!");
    }

    // simple method to test
    public static String greet(String name) {
        // String.isBlank() was introduced in Java 11. Use a Java 8-compatible check.
        if (name == null || name.trim().isEmpty()) return "Hello, world!";
        return "Hello, " + name + "!";
    }
}
