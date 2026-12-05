/*
 * Question: Implement arithmetic operations using a custom functional interface.
 * Input: 10, 5
 * Expected output:
 * 15
 * 50
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class Operation {
    @FunctionalInterface
    interface Arithmetic {
        int apply(int a, int b);
    }

    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        Arithmetic add = (a, b) -> a + b;
        Arithmetic multiply = (a, b) -> a * b;

        // Apply the operation and display the result.
        System.out.println(add.apply(10, 5));
        System.out.println(multiply.apply(10, 5));
    }
}
