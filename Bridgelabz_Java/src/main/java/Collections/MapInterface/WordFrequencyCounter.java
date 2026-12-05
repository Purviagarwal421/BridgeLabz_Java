/*
 * Question: Count word occurrences without case sensitivity.
 * Input: Java is fun. Java is useful!
 * Output: {java=2, is=2, fun=1, useful=1}
 */
package Collections.MapInterface;

import java.util.*;

public class WordFrequencyCounter {
    public static Map<String, Integer> countWords(String text) {
        Map<String, Integer> frequency = new LinkedHashMap<>();
        // Normalize case and split on non-letter or non-digit characters.
        String[] words = text.toLowerCase(Locale.ROOT).split("[^\\p{L}\\p{N}]+");
        for (String word : words) {
            // Skip empty tokens and increment word count.
            if (!word.isEmpty()) frequency.merge(word, 1, Integer::sum);
        }
        return frequency;
    }
    public static void main(String[] args) {
        System.out.println(countWords("Java is fun. Java is useful!"));
    }
}
