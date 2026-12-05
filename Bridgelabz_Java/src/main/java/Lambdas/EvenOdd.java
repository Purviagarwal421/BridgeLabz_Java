/*
 * Question: Check whether an integer is even using a lambda.
 * Input: 7, 8
 * Expected output:
 * Odd
 * Even
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class EvenOdd {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        Predicate<Integer> even = n -> n % 2 == 0;

        // Apply the operation and display the result.
        for (int n : List.of(7, 8)) {
            System.out.println(even.test(n) ? "Even" : "Odd");
        }
    }
}
