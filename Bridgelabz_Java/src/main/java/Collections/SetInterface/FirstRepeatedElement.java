/*
 * Question: Find the first element that repeats
 * while traversing a list using a HashSet.
 *
 * Input: [10, 20, 30, 20, 40, 10]
 * Output: 20
 */

package Collections.SetInterface;

import java.util.*;

public class FirstRepeatedElement {

    // Method to find the first repeated element
    public static Integer findFirstRepeated(
            List<Integer> list) {

        // Create a set to store visited elements
        Set<Integer> seen = new HashSet<>();

        // Traverse each element in the list
        for (int num : list) {

            // Return the element if it already exists
            if (!seen.add(num)) {
                return num;
            }
        }

        // Return null if no repeated element exists
        return null;
    }

    public static void main(String[] args) {

        // Initialize the list
        List<Integer> list =
                Arrays.asList(10, 20, 30, 20, 40, 10);

        // Find the first repeated element
        Integer result = findFirstRepeated(list);

        // Display the result
        if (result != null) {
            System.out.println(result);
        } else {
            System.out.println("No repeated element");
        }
    }
}