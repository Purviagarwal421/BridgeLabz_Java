/*
 * Question: Filter even numbers from a list.
 * Input: [1, 2, 3, 4]
 * Output: [2, 4]
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class EvenNumbers {
    public static void main(String[] args) {
        // Keep only even numbers using filter.
        System.out.println(List.of(1, 2, 3, 4).stream().filter(n -> n % 2 == 0).toList());
    }
}
