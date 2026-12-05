/*
 * Question: Count marks at least 40 in two classes using separate threads.
 * Input: [30, 50, 70], [40, 20, 60]
 * Output: 4
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class CountPassingInTwoClasses {
    static void countPassing(int[] marks, AtomicInteger count) {
        for (int mark : marks) if (mark >= 40) count.incrementAndGet();
    }
    public static void main(String[] args) throws InterruptedException {
        int[] a = {30, 50, 70}, b = {40, 20, 60};
        AtomicInteger count = new AtomicInteger();
        // Count passing students independently in each class.
        Thread first = new Thread(() -> countPassing(a, count));
        Thread second = new Thread(() -> countPassing(b, count));
        first.start(); second.start();
        first.join(); second.join();
        System.out.println(count.get());
    }
}
