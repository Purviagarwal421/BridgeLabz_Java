/*
 * Question: Find the first non-repeating character in a string.
 * Input: swiss
 * Output: w
 */
package Collections.MapInterface;

import java.util.*;

public class FirstNonRepeating {
    public static Character findFirst(String text) {
        Map<Character, Integer> frequency = new LinkedHashMap<>();
        // Count characters while preserving their first occurrence order.
        for (char ch : text.toCharArray()) frequency.merge(ch, 1, Integer::sum);
        // Return the first character with frequency one.
        for (Map.Entry<Character, Integer> entry : frequency.entrySet()) {
            if (entry.getValue() == 1) return entry.getKey();
        }
        return null;
    }
    public static void main(String[] args) {
        System.out.println(findFirst("swiss"));
    }
}
