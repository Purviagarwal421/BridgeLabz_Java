/*
 * Question: Issue six unique tickets from two concurrent counters.
 * Input: Two counters, three tickets each
 * Output: [1, 2, 3, 4, 5, 6]
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class IssueUniqueQueueTickets {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger next = new AtomicInteger();
        Set<Integer> tickets = ConcurrentHashMap.newKeySet();
        // Atomic increment ensures every ticket number is unique.
        Runnable issue = () -> { for (int i = 0; i < 3; i++) tickets.add(next.incrementAndGet()); };
        Thread a = new Thread(issue), b = new Thread(issue);
        a.start(); b.start(); a.join(); b.join();
        System.out.println(new TreeSet<>(tickets));
    }
}
