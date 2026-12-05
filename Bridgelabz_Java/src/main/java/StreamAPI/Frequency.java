/*
 * Question: Count occurrences of each element.
 * Input: [1, 2, 1]
 * Output: {1=2, 2=1}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class Frequency {
    public static void main(String[] args) {
        // Group identical elements and count occurrences.
        System.out.println((Object) List.of(1, 2, 1).stream().collect(Collectors.groupingBy(Function.identity(), TreeMap::new, Collectors.counting())));
    }
}
