/*
 * Question: Convert strings to uppercase using a Function lambda.
 * Input: java
 * Expected output:
 * JAVA
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class UpperCase {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        Function<String, String> upper = s -> s.toUpperCase(Locale.ROOT);

        // Apply the operation and display the result.
        System.out.println(upper.apply("java"));
    }
}
