/*
 * Question: Sum order amounts strictly greater than 100.
 * Input: [50, 150, 200]
 * Output: 350
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SumOrdersOverMinimum {
    public static void main(String[] args) {
        // Filter qualifying orders and sum their amounts.
        System.out.println(List.of(50, 150, 200).stream().filter(n -> n > 100).mapToInt(Integer::intValue).sum());
    }
}
