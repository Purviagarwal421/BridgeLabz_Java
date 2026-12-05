/*
 * Question: Merge two lists by alternatively selecting
 * elements from each list. If one list is longer,
 * append its remaining elements.
 *
 * Input:
 * List 1: [1, 2, 3, 4]
 * List 2: [10, 20, 30]
 *
 * Output: [1, 10, 2, 20, 3, 30, 4]
 */

package Collections.ListInterface;

import java.util.*;

public class MergeListsInTurn {

    // Method to merge two lists alternatively
    public static List<Integer> mergeLists(
            List<Integer> list1, List<Integer> list2) {

        // Create a list to store the merged elements
        List<Integer> result = new ArrayList<>();

        // Find the maximum size of the two lists
        int max = Math.max(list1.size(), list2.size());

        // Traverse both lists
        for (int i = 0; i < max; i++) {

            // Add element from the first list if available
            if (i < list1.size()) {
                result.add(list1.get(i));
            }

            // Add element from the second list if available
            if (i < list2.size()) {
                result.add(list2.get(i));
            }
        }

        return result;
    }

    public static void main(String[] args) {

        // Initialize the two lists
        List<Integer> list1 = Arrays.asList(1, 2, 3, 4);
        List<Integer> list2 = Arrays.asList(10, 20, 30);

        // Display the merged list
        System.out.println(mergeLists(list1, list2));
    }
}