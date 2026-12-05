/*
 * Question: Print each name using a Consumer lambda.
 * Input: Aman, Riya
 * Expected output:
 * Aman
 * Riya
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class PrintNamesWithConsumer {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        List<String> names = List.of("Aman", "Riya");
        Consumer<String> print = name -> System.out.println(name);

        // Apply the operation and display the result.
        names.forEach(print);
    }
}
