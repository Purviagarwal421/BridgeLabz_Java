/*
 * Question: Count names grouped by their first letter.
 * Input: [Aman, Anu, Riya]
 * Output: {A=2, R=1}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class CountNamesByInitial {
    public static void main(String[] args) {
        // Group names by initial and count each group.
        System.out.println((Object) List.of("Aman", "Anu", "Riya").stream().collect(Collectors.groupingBy(s -> s.charAt(0), TreeMap::new, Collectors.counting())));
    }
}
