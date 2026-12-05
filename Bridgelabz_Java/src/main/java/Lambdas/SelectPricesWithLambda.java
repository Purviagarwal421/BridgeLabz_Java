/*
 * Question: Select prices greater than or equal to 100 using a lambda.
 * Input: 50, 100, 150
 * Expected output:
 * [100, 150]
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class SelectPricesWithLambda {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        List<Integer> prices = List.of(50, 100, 150);
        List<Integer> selected = new ArrayList<>();
        Predicate<Integer> eligible = price -> price >= 100;

        // Apply the operation and display the result.
        prices.forEach(price -> {
            if (eligible.test(price)) selected.add(price);
        });
        System.out.println(selected);
    }
}
