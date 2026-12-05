/*
 * Question: Implement stack push, pop and peek using two queues.
 * Input: push 10, push 20, peek, pop, pop
 * Output: 20 20 10
 */
package Collections.QueueInterface;

import java.util.*;

public class StackUsingQueues {
    private Queue<Integer> primary = new ArrayDeque<>();
    private Queue<Integer> secondary = new ArrayDeque<>();

    // Place the newest element at the front of the primary queue.
    public void push(int value) {
        secondary.offer(value);
        while (!primary.isEmpty()) secondary.offer(primary.poll());
        Queue<Integer> temp = primary;
        primary = secondary;
        secondary = temp;
    }

    // Remove the most recently pushed element.
    public int pop() { return primary.remove(); }

    // Inspect the top without removing it.
    public int peek() { return primary.element(); }

    public boolean isEmpty() { return primary.isEmpty(); }
    public static void main(String[] args) {
        StackUsingQueues stack = new StackUsingQueues();
        stack.push(10);
        stack.push(20);
        // Demonstrate last-in-first-out behavior.
        System.out.println(stack.peek() + " " + stack.pop() + " " + stack.pop());
    }
}
