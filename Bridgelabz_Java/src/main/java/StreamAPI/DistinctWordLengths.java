/*
 * Question: Find sorted distinct word lengths.
 * Input: [cat, dog, apple]
 * Output: [3, 5]
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class DistinctWordLengths {
    public static void main(String[] args) {
        // Transform words to lengths, remove duplicates and sort.
        System.out.println(List.of("cat", "dog", "apple").stream().map(String::length).distinct().sorted().toList());
    }
}
