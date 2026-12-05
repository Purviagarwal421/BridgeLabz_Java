/*
 * Question: Use a BinaryOperator to choose the shipment with the lowest delivery time.
 * Input: 5, 2, 4
 * Output: 2
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class KeepBestShipment {
    public static void main(String[] args) {
        BinaryOperator<Integer> best = BinaryOperator.minBy(Integer::compareTo);
        // Reduce all delivery times to the minimum.
        System.out.println(List.of(5, 2, 4).stream().reduce(best).orElseThrow());
    }
}
