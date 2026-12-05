/*
 * Question: Find all duplicate elements in a list
 * using the Set interface.
 *
 * Input: [1, 2, 3, 2, 4, 5, 3, 2]
 * Output: [2, 3]
 */

package Collections.SetInterface;

import java.util.*;

public class FindDuplicates {

    // Method to find duplicate elements in a list
    public static Set<Integer> findDuplicates(
            List<Integer> list) {

        // Store elements that have already been visited
        Set<Integer> seen = new HashSet<>();

        // Store duplicate elements
        Set<Integer> duplicates = new LinkedHashSet<>();

        // Traverse each element in the list
        for (int num : list) {

            // add() returns false if the element already exists
            if (!seen.add(num)) {
                duplicates.add(num);
            }
        }

        return duplicates;
    }

    public static void main(String[] args) {

        // Initialize a list containing duplicates
        List<Integer> list =
                Arrays.asList(1, 2, 3, 2, 4, 5, 3, 2);

        // Display duplicate elements
        System.out.println(findDuplicates(list));
    }
}