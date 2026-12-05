/*
 * Question: Reverse a queue using a stack.
 * Input: [1, 2, 3, 4]
 * Output: [4, 3, 2, 1]
 */
package Collections.QueueInterface;

import java.util.*;

public class ReverseQueue {
    public static void main(String[] args) {
        Queue<Integer> queue = new ArrayDeque<>(List.of(1, 2, 3, 4));
        Deque<Integer> stack = new ArrayDeque<>();
        // Push each queue element onto the stack.
        while (!queue.isEmpty()) stack.push(queue.poll());
        // Pop elements back into the queue in reverse order.
        while (!stack.isEmpty()) queue.offer(stack.pop());
        System.out.println(queue);
    }
}
