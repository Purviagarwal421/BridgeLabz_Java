/*
 * Question: Find the smallest positive lap time from a list.
 * Input: [65, -1, 62, 70]
 * Output: 62
 */
package Optionals;

import java.util.*;

public class FindFastestValidLap {
    public static void main(String[] args) {
        List<Integer> laps = List.of(65, -1, 62, 70);
        // Ignore invalid times before finding the minimum.
        Optional<Integer> fastest = laps.stream().filter(t -> t > 0).min(Integer::compareTo);
        System.out.println(fastest.map(String::valueOf).orElse("No valid lap"));
    }
}
