/*
 * Question: Sum signed payment events by order.
 * Input: O1: +100, -20; O2: +50
 * Output: {O1=80, O2=50}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class ReconcilePaymentEvents {
    record Payment(String order, int amount) {}

    public static void main(String[] args) {
        // Group payments and refunds by order and calculate net totals.
        List<Payment> events = List.of(new Payment("O1", 100), new Payment("O1", -20), new Payment("O2", 50));
        System.out.println((Object) events.stream().collect(Collectors.groupingBy(Payment::order, TreeMap::new, Collectors.summingInt(Payment::amount))));
    }
}
