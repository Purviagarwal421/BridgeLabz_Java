/*
 * Question: Wait until an order is ready using wait and notifyAll.
 * Input: One order
 * Output: Order ready
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class WaitForOrderReady {
    private boolean ready;
    synchronized void awaitReady() throws InterruptedException {
        // Recheck the condition after every wakeup.
        while (!ready) wait();
    }
    synchronized void markReady() {
        ready = true;
        notifyAll();
    }
    public static void main(String[] args) throws InterruptedException {
        WaitForOrderReady order = new WaitForOrderReady();
        // The customer waits until the preparation thread signals readiness.
        Thread customer = new Thread(() -> {
            try { order.awaitReady(); System.out.println("Order ready"); }
            catch (InterruptedException e) { Thread.currentThread().interrupt(); }
        });
        Thread kitchen = new Thread(order::markReady);
        customer.start(); kitchen.start(); customer.join(); kitchen.join();
    }
}
