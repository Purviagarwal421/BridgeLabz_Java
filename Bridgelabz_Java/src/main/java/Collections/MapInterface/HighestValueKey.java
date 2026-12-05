/*
 * Question: Find the key associated with the largest value.
 * Input: {A=10, B=30, C=20}
 * Output: B
 */
package Collections.MapInterface;

import java.util.*;

public class HighestValueKey {
    public static String highestKey(Map<String, Integer> map) {
        // Compare entries by value; choose the first key on ties.
        String best = null;
        int maximum = Integer.MIN_VALUE;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (best == null || entry.getValue() > maximum) {
                maximum = entry.getValue();
                best = entry.getKey();
            }
        }
        return best;
    }
    public static void main(String[] args) {
        System.out.println(highestKey(Map.of("A", 10, "B", 30, "C", 20)));
    }
}
