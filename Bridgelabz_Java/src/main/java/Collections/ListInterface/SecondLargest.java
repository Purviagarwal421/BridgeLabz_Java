/*
 * Question: Find the second-largest distinct element
 * in a list using Java Collections.
 *
 * Input: [10, 30, 20, 50, 50, 40]
 * Output: 40
 */

package Collections.ListInterface;

import java.util.*;

public class SecondLargest {

    // Method to find the second-largest distinct element
    public static int findSecondLargest(
            List<Integer> list) {

        // TreeSet removes duplicates and sorts elements
        TreeSet<Integer> set = new TreeSet<>(list);

        // Check if at least two distinct elements exist
        if (set.size() < 2) {
            throw new IllegalArgumentException(
                    "No second largest element exists");
        }

        // Remove the largest element
        set.pollLast();

        // Return the second-largest element
        return set.last();
    }

    public static void main(String[] args) {

        // Initialize the list
        List<Integer> list =
                Arrays.asList(10, 30, 20, 50, 50, 40);

        // Display the second-largest element
        System.out.println(findSecondLargest(list));
    }
}