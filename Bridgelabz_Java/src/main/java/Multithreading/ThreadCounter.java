/*
 * Question: Increment a shared counter 1000 times per thread without losing updates.
 * Input: Two threads, 1000 increments each
 * Output: 2000
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ThreadCounter {
    public static void main(String[] args) throws InterruptedException {
        AtomicInteger counter = new AtomicInteger();
        // Atomic increments prevent race conditions.
        Runnable task = () -> { for (int i = 0; i < 1000; i++) counter.incrementAndGet(); };
        Thread a = new Thread(task), b = new Thread(task);
        a.start(); b.start(); a.join(); b.join();
        System.out.println(counter.get());
    }
}
