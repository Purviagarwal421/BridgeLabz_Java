/*
 * Question: Invert a map, grouping original keys when values repeat.
 * Input: {A=1, B=2, C=1}
 * Output: {1=[A, C], 2=[B]}
 */
package Collections.MapInterface;

import java.util.*;

public class InvertMap {
    public static <K, V> Map<V, List<K>> invert(Map<K, V> map) {
        Map<V, List<K>> result = new LinkedHashMap<>();
        // Use original values as keys without losing duplicate mappings.
        map.forEach((key, value) ->
                result.computeIfAbsent(value, v -> new ArrayList<>()).add(key));
        return result;
    }
    public static void main(String[] args) {
        Map<String, Integer> map = new LinkedHashMap<>();
        map.put("A", 1);
        map.put("B", 2);
        map.put("C", 1);
        System.out.println(invert(map));
    }
}
