/*
 * Question: Given a list of strings, count the frequency
 * of each string using Java Collections.
 *
 * Input: [Apple, Mango, Apple, Banana, Mango, Apple]
 * Output: {Apple=3, Mango=2, Banana=1}
 */

package Collections.ListInterface;

import java.util.*;

public class FrequencyString {

    // Method to calculate the frequency of each string
    public static Map<String, Integer> findFrequency(
            List<String> list) {

        // LinkedHashMap preserves insertion order
        Map<String, Integer> map = new LinkedHashMap<>();

        // Traverse each string in the list
        for (String str : list) {

            // Update the frequency of the current string
            map.put(str, map.getOrDefault(str, 0) + 1);
        }

        return map;
    }

    public static void main(String[] args) {

        // Initialize the list of strings
        List<String> list = Arrays.asList(
                "Apple", "Mango", "Apple",
                "Banana", "Mango", "Apple"
        );

        // Display the frequency of each string
        System.out.println(findFrequency(list));
    }
}