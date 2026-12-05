/*
 * Question: Route temperature readings to consumers according to a predicate.
 * Input: 25, 40
 * Output: Normal: 25
 * Alert: 40
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RouteTemperatureReadings {
    public static void main(String[] args) {
        Predicate<Integer> hot = t -> t >= 35;
        Consumer<Integer> normal = t -> System.out.println("Normal: " + t);
        Consumer<Integer> alert = t -> System.out.println("Alert: " + t);
        // Select the consumer according to the reading.
        for (int t : List.of(25, 40)) (hot.test(t) ? alert : normal).accept(t);
    }
}
