/*
 * Question: Build greeting labels from a list of names using a lambda.
 * Input: Aman, Riya
 * Expected output:
 * [Hello Aman, Hello Riya]
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class BuildGreetingLabels {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        List<String> names = List.of("Aman", "Riya");
        Function<String, String> greet = name -> "Hello " + name;
        List<String> labels = new ArrayList<>();

        // Apply the operation and display the result.
        names.forEach(name -> labels.add(greet.apply(name)));
        System.out.println(labels);
    }
}
