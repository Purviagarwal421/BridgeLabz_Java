/*
 * Question: Find the common elements between two sets
 * using the Set interface.
 *
 * Input:
 * Set A: [1, 2, 3, 4, 5]
 * Set B: [3, 4, 5, 6, 7]
 *
 * Output: [3, 4, 5]
 */

package Collections.SetInterface;

import java.util.*;

public class Common {

    // Method to find common elements between two sets
    public static Set<Integer> findCommon(
            Set<Integer> setA, Set<Integer> setB) {

        // Create a copy to preserve the original set
        Set<Integer> result = new TreeSet<>(setA);

        // Retain only elements present in both sets
        result.retainAll(setB);

        return result;
    }

    public static void main(String[] args) {

        // Initialize two sets
        Set<Integer> setA = Set.of(1, 2, 3, 4, 5);
        Set<Integer> setB = Set.of(3, 4, 5, 6, 7);

        // Display common elements
        System.out.println(findCommon(setA, setB));
    }
}