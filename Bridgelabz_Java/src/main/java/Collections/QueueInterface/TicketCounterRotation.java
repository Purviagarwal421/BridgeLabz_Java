/*
 * Question: Rotate a queue by moving the front ticket to the rear k times.
 * Input: [101, 102, 103, 104], k=2
 * Output: [103, 104, 101, 102]
 */
package Collections.QueueInterface;

import java.util.*;

public class TicketCounterRotation {
    public static void main(String[] args) {
        Queue<Integer> tickets = new ArrayDeque<>(List.of(101, 102, 103, 104));
        int k = 2;
        // A full rotation leaves the order unchanged.
        if (!tickets.isEmpty()) {
            for (int i = 0; i < k % tickets.size(); i++) {
                tickets.offer(tickets.poll());
            }
        }
        System.out.println(tickets);
    }
}
