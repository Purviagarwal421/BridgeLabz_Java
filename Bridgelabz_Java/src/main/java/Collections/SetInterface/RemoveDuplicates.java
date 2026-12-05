/*
 * Question: Remove duplicate elements from a list
 * using a LinkedHashSet while preserving insertion order.
 *
 * Input: [5, 2, 3, 5, 2, 4, 3]
 * Output: [5, 2, 3, 4]
 */

package Collections.SetInterface;

import java.util.*;

public class RemoveDuplicates {

    // Method to remove duplicates from a list
    public static List<Integer> removeDuplicates(
            List<Integer> list) {

        // LinkedHashSet removes duplicates and preserves order
        Set<Integer> uniqueElements = new LinkedHashSet<>(list);

        // Convert the set back into a list
        return new ArrayList<>(uniqueElements);
    }

    public static void main(String[] args) {

        // Initialize a list containing duplicate elements
        List<Integer> list =
                Arrays.asList(5, 2, 3, 5, 2, 4, 3);

        // Display the list without duplicates
        System.out.println(removeDuplicates(list));
    }
}