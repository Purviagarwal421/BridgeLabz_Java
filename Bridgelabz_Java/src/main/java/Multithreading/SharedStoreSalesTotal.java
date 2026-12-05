/*
 * Question: Safely combine sales from two counters.
 * Input: 100, 200
 * Output: 300
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SharedStoreSalesTotal {
    private int total;
    // Synchronization prevents lost updates.
    synchronized void add(int sale) { total += sale; }
    public static void main(String[] args) throws InterruptedException {
        SharedStoreSalesTotal store = new SharedStoreSalesTotal();
        // Update the same total from two threads.
        Thread a = new Thread(() -> store.add(100));
        Thread b = new Thread(() -> store.add(200));
        a.start(); b.start(); a.join(); b.join();
        System.out.println(store.total);
    }
}
