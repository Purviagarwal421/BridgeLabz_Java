/*
 * Question: Find the average of marks at least 40.
 * Input: [20, 50, 70]
 * Output: 60.0
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class AveragePassingMarks {
    public static void main(String[] args) {
        // Filter passing marks and calculate their average.
        System.out.println(List.of(20, 50, 70).stream().filter(n -> n >= 40).mapToInt(Integer::intValue).average().orElse(0));
    }
}
