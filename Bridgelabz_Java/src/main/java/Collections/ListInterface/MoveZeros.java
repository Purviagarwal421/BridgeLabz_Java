/*
 * Question: Move all zeros to the end of a list
 * without changing the relative order of non-zero
 * elements.
 *
 * Input: [0, 1, 0, 3, 12, 0, 5]
 * Output: [1, 3, 12, 5, 0, 0, 0]
 */

package Collections.ListInterface;

import java.util.*;

public class MoveZeros {

    // Method to move all zeros to the end
    public static List<Integer> moveZeros(
            List<Integer> list) {

        // Create a list to store the result
        List<Integer> result = new ArrayList<>();

        // Initialize a counter for zeros
        int zeroCount = 0;

        // Traverse each element in the list
        for (int num : list) {

            // Count zeros and store non-zero elements
            if (num == 0) {
                zeroCount++;
            } else {
                result.add(num);
            }
        }

        // Append all counted zeros to the end
        for (int i = 0; i < zeroCount; i++) {
            result.add(0);
        }

        return result;
    }

    public static void main(String[] args) {

        // Initialize the list
        List<Integer> list =
                Arrays.asList(0, 1, 0, 3, 12, 0, 5);

        // Display the updated list
        System.out.println(moveZeros(list));
    }
}