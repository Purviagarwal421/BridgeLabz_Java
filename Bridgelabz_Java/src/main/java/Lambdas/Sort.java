/*
 * Question: Sort integers in descending order using a comparator lambda.
 * Input: 3, 1, 5, 2
 * Expected output:
 * [5, 3, 2, 1]
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class Sort {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        List<Integer> numbers = new ArrayList<>(List.of(3, 1, 5, 2));

        // Apply the operation and display the result.
        numbers.sort((a, b) -> Integer.compare(b, a));
        System.out.println(numbers);
    }
}
