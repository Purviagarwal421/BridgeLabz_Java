/*
 * Question: Simulate a FIFO customer service counter.
 * Input: A, B, C
 * Output: Served: A; Waiting: [B, C]
 */
package Collections.QueueInterface;

import java.util.*;

public class ServiceCounterQueue {
    public static void main(String[] args) {
        Queue<String> customers = new ArrayDeque<>();
        // Customers join at the rear.
        customers.offer("A");
        customers.offer("B");
        customers.offer("C");
        // Serve the customer at the front.
        System.out.println("Served: " + customers.poll() + "; Waiting: " + customers);
    }
}
