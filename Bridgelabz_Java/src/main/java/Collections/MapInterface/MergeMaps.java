/*
 * Question: Merge two maps by adding values for common keys.
 * Input: {A=10, B=20}, {B=5, C=30}
 * Output: {A=10, B=25, C=30}
 */
package Collections.MapInterface;

import java.util.*;

public class MergeMaps {
    public static Map<String, Integer> mergeMaps(Map<String, Integer> a, Map<String, Integer> b) {
        // Copy the first map to avoid modifying either input.
        Map<String, Integer> result = new TreeMap<>(a);
        // Sum values when a key appears in both maps.
        b.forEach((key, value) -> result.merge(key, value, Integer::sum));
        return result;
    }
    public static void main(String[] args) {
        System.out.println(mergeMaps(Map.of("A", 10, "B", 20), Map.of("B", 5, "C", 30)));
    }
}
