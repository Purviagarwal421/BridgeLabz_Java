/*
 * Question: Find the difference between two sets,
 * containing elements present in Set A but not in Set B.
 *
 * Input:
 * Set A: [1, 2, 3, 4, 5]
 * Set B: [3, 4, 5, 6, 7]
 *
 * Output: [1, 2]
 */

package Collections.SetInterface;

import java.util.*;

public class Difference {

    // Method to calculate the difference between two sets
    public static Set<Integer> findDifference(
            Set<Integer> setA, Set<Integer> setB) {

        // Create a copy of the first set
        Set<Integer> result = new TreeSet<>(setA);

        // Remove elements that are present in the second set
        result.removeAll(setB);

        return result;
    }

    public static void main(String[] args) {

        // Initialize both sets
        Set<Integer> setA = Set.of(1, 2, 3, 4, 5);
        Set<Integer> setB = Set.of(3, 4, 5, 6, 7);

        // Display the difference
        System.out.println(findDifference(setA, setB));
    }
}