/*
 * Question: Transfer three items from a producer to a consumer using a bounded blocking queue.
 * Input: 1, 2, 3
 * Output: [1, 2, 3]
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ProducerConsumer {
    public static void main(String[] args) throws InterruptedException {
        BlockingQueue<Integer> queue = new ArrayBlockingQueue<>(1);
        List<Integer> consumed = new ArrayList<>();
        // put and take block when the queue is full or empty.
        Thread producer = new Thread(() -> {
            try { for (int i = 1; i <= 3; i++) queue.put(i); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread consumer = new Thread(() -> {
            try { for (int i = 0; i < 3; i++) consumed.add(queue.take()); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        producer.start(); consumer.start(); producer.join(); consumer.join();
        System.out.println(consumed);
    }
}
