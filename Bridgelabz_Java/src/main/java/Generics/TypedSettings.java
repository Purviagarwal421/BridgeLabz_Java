/*
 * Question: Store settings using typed keys and runtime type validation.
 * Input: port=8080
 * Output: 8080
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class TypedSettings {
    private final Map<String,Object> values = new HashMap<>();
    static class Key<T> {
        final String name;
        final Class<T> type;
        Key(String name, Class<T> type) { this.name = name; this.type = type; }
    }
    // Validate the value against the key type.
    <T> void put(Key<T> key, T value) { values.put(key.name, key.type.cast(value)); }
    <T> T get(Key<T> key) { return key.type.cast(values.get(key.name)); }
    public static void main(String[] args) {
        TypedSettings settings = new TypedSettings();
        Key<Integer> port = new Key<>("port", Integer.class);
        settings.put(port, 8080);
        System.out.println(settings.get(port));
    }
}
