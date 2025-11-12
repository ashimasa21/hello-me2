package com.example.hellome;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NameFormatterTest {

    @Test
    public void normalize_null_returnsEmpty() {
        assertEquals("", NameFormatter.normalize(null));
    }

    @Test
    public void normalize_trimsAndCapitalizes() {
        assertEquals("Alice", NameFormatter.normalize(" alice "));
        assertEquals("Bob Smith", NameFormatter.normalize("bob SMITH"));
        assertEquals("Multiple Spaces", NameFormatter.normalize("  multiple   spaces  "));
    }
}
