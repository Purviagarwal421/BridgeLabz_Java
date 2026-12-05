/*
 * Question: Apply a score adjustment using a Function.
 * Input: 70, bonus 5
 * Expected output:
 * 75
 */
package Lambdas;

import java.util.*;
import java.util.function.*;

public class ApplyScoreAdjustment {
    public static void main(String[] args) {
        // Initialize sample data and define the lambda where needed.
        Function<Integer, Integer> adjust = score -> score + 5;

        // Apply the operation and display the result.
        System.out.println(adjust.apply(70));
    }
}
