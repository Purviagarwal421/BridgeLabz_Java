/*
 * Question: Find the highest number.
 * Input: [10, 30, 20]
 * Output: 30
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Highest {
    public static void main(String[] args) {
        // Use max with a comparator to find the largest number.
        System.out.println(List.of(10, 30, 20).stream().max(Integer::compareTo).orElseThrow());
    }
}
