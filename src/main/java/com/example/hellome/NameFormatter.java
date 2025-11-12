package com.example.hellome;

import org.apache.commons.lang3.StringUtils;

public class NameFormatter {

    /**
     * Normalize a name: null -> empty string, collapse whitespace, and
     * capitalize each word (first letter uppercase, rest lowercase).
     */
    public static String normalize(String name) {
        if (name == null) return "";
        String trimmed = StringUtils.normalizeSpace(name);
        if (trimmed.isEmpty()) return "";

        String[] parts = StringUtils.split(trimmed, ' ');
        for (int i = 0; i < parts.length; i++) {
            String p = parts[i].toLowerCase();
            parts[i] = StringUtils.capitalize(p);
        }
        return StringUtils.join(parts, ' ');
    }
}
