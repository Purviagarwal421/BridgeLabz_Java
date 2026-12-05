/*
 * Question: Apply a bonus and then cap a score using composed functions.
 * Input: 80, bonus 15, cap 90
 * Output: 90
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ApplyScoreAdjustments {
    public static void main(String[] args) {
        Function<Integer,Integer> bonus = n -> n + 15;
        Function<Integer,Integer> cap = n -> Math.min(n, 90);
        // Compose adjustments in their required order.
        System.out.println(bonus.andThen(cap).apply(80));
    }
}
