/*
 * Question: Serve customers alternately from two queues.
 * Input: [A, B], [C, D, E]
 * Output: [A, C, B, D, E]
 */
package Collections.QueueInterface;

import java.util.*;

public class AlternateCounterQueues {
    public static void main(String[] args) {
        Queue<String> a = new ArrayDeque<>(List.of("A", "B"));
        Queue<String> b = new ArrayDeque<>(List.of("C", "D", "E"));
        List<String> result = new ArrayList<>();
        // Alternate between the queues until both are empty.
        while (!a.isEmpty() || !b.isEmpty()) {
            if (!a.isEmpty()) result.add(a.poll());
            if (!b.isEmpty()) result.add(b.poll());
        }
        System.out.println(result);
    }
}
