/*
 * Question: Sum two groups of marks concurrently and combine the results.
 * Input: [10, 20], [30, 40]
 * Output: 100
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SumMarksWithTwoThreads {
    public static void main(String[] args) throws InterruptedException {
        int[] partial = new int[2];
        // Each thread writes to a different result slot.
        Thread a = new Thread(() -> partial[0] = Arrays.stream(new int[]{10, 20}).sum());
        Thread b = new Thread(() -> partial[1] = Arrays.stream(new int[]{30, 40}).sum());
        a.start(); b.start(); a.join(); b.join();
        System.out.println(partial[0] + partial[1]);
    }
}
