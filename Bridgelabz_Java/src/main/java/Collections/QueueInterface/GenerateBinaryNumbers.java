/*
 * Question: Generate binary numbers from 1 to n using a queue.
 * Input: 5
 * Output: [1, 10, 11, 100, 101]
 */
package Collections.QueueInterface;

import java.util.*;

public class GenerateBinaryNumbers {
    public static void main(String[] args) {
        int n = 5;
        Queue<String> queue = new ArrayDeque<>();
        List<String> result = new ArrayList<>();
        queue.offer("1");
        // Generate two binary children from each string.
        for (int i = 0; i < n; i++) {
            String current = queue.poll();
            result.add(current);
            queue.offer(current + "0");
            queue.offer(current + "1");
        }
        System.out.println(result);
    }
}
