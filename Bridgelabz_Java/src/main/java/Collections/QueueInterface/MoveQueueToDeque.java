/*
 * Question: Transfer queue elements to a deque preserving order.
 * Input: [1, 2, 3]
 * Output: [1, 2, 3]
 */
package Collections.QueueInterface;

import java.util.*;

public class MoveQueueToDeque {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>(List.of(1, 2, 3));
        Deque<Integer> deque = new ArrayDeque<>();
        // Remove from the head and append to the tail.
        while (!queue.isEmpty()) deque.offerLast(queue.poll());
        System.out.println(deque);
    }
}
