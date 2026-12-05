/*
 * Question: Process urgent print jobs before normal jobs using a deque.
 * Input: Normal1, Normal2, Urgent1
 * Output: [Urgent1, Normal1, Normal2]
 */
package Collections.QueueInterface;

import java.util.*;

public class UrgentPrintJobs {
    public static void main(String[] args) {
        Deque<String> jobs = new ArrayDeque<>();
        // Normal jobs join the rear; urgent jobs join the front.
        jobs.offerLast("Normal1");
        jobs.offerLast("Normal2");
        jobs.offerFirst("Urgent1");
        List<String> printed = new ArrayList<>();
        while (!jobs.isEmpty()) printed.add(jobs.pollFirst());
        System.out.println(printed);
    }
}
