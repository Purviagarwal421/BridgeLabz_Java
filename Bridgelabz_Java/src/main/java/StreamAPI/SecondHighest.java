/*
 * Question: Find the second-highest distinct number.
 * Input: [50, 50, 30, 20]
 * Output: 30
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SecondHighest {
    public static void main(String[] args) {
        // Remove duplicates, sort descending and skip the maximum.
        System.out.println(List.of(50, 50, 30, 20).stream().distinct().sorted(Comparator.reverseOrder()).skip(1).findFirst().orElseThrow());
    }
}
