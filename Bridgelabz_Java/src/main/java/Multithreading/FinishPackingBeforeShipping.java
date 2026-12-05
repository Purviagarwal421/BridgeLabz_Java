/*
 * Question: Ensure packing finishes before shipping begins using join.
 * Input: One order
 * Output: Packed; Shipped
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class FinishPackingBeforeShipping {
    public static void main(String[] args) throws InterruptedException {
        Thread packing = new Thread(() -> System.out.println("Packed"));
        Thread shipping = new Thread(() -> System.out.println("Shipped"));
        // Wait for packing before starting shipping.
        packing.start(); packing.join();
        shipping.start(); shipping.join();
    }
}
