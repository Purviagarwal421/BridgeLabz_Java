/*
 * Question: Sort names by length using a comparator lambda.
 * Input: Rahul, Al, Riya
 * Expected output:
 * [Al, Riya, Rahul]
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class SortNamesByLength {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        List<String> names = new ArrayList<>(List.of("Rahul", "Al", "Riya"));

        // Apply the operation and display the result.
        names.sort((a, b) -> Integer.compare(a.length(), b.length()));
        System.out.println(names);
    }
}
