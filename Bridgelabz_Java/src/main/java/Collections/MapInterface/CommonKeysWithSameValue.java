/*
 * Question: Find keys that have equal values in both maps.
 * Input: {A=1, B=2}, {A=1, B=3}
 * Output: [A]
 */
package Collections.MapInterface;

import java.util.*;

public class CommonKeysWithSameValue {
    public static <K, V> Set<K> findCommon(Map<K, V> a, Map<K, V> b) {
        Set<K> result = new LinkedHashSet<>();
        // Check both key presence and equality of values.
        for (K key : a.keySet()) {
            if (b.containsKey(key) && Objects.equals(a.get(key), b.get(key))) {
                result.add(key);
            }
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(findCommon(Map.of("A", 1, "B", 2),
                                      Map.of("A", 1, "B", 3)));
    }
}
