/*
 * Question: Combine username validation predicates.
 * Input: Purvi123
 * Expected output:
 * true
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class CombineValidationLambdas {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        Predicate<String> length = s -> s.length() >= 6;
        Predicate<String> lettersAndDigits = s -> s.matches("[A-Za-z0-9]+");

        // Apply the operation and display the result.
        System.out.println(length.and(lettersAndDigits).test("Purvi123"));
    }
}
