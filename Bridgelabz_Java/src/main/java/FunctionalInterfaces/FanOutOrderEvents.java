/*
 * Question: Send an order event to two consumers.
 * Input: ORD101
 * Output: Log: ORD101
 * Notify: ORD101
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FanOutOrderEvents {
    public static void main(String[] args) {
        Consumer<String> log = s -> System.out.println("Log: " + s);
        Consumer<String> notify = s -> System.out.println("Notify: " + s);
        // Invoke both consumers for the same event.
        log.andThen(notify).accept("ORD101");
    }
}
