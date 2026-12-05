/*
 * Question: Move all marked elements to the end of
 * a list while maintaining the relative order of
 * both marked and unmarked elements.
 *
 * Input:
 * List: [1, 2, 3, 4, 2, 5]
 * Marked items: [2, 4]
 *
 * Output: [1, 3, 5, 2, 4, 2]
 */

package Collections.ListInterface;

import java.util.*;

public class MoveMarkedItems {

    // Method to move marked elements to the end
    public static List<Integer> moveItems(
            List<Integer> list, Set<Integer> marked) {

        // Create separate lists for marked and unmarked items
        List<Integer> normal = new ArrayList<>();
        List<Integer> markedItems = new ArrayList<>();

        // Traverse each element in the original list
        for (int num : list) {

            // Check whether the element is marked
            if (marked.contains(num)) {
                markedItems.add(num);
            } else {
                normal.add(num);
            }
        }

        // Append marked items to the end of the normal list
        normal.addAll(markedItems);

        return normal;
    }

    public static void main(String[] args) {

        // Initialize the original list
        List<Integer> list =
                Arrays.asList(1, 2, 3, 4, 2, 5);

        // Define the marked elements
        Set<Integer> marked = Set.of(2, 4);

        // Display the updated list
        System.out.println(moveItems(list, marked));
    }
}