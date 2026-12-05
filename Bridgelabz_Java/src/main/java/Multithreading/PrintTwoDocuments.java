/*
 * Question: Print two documents using separate threads.
 * Input: Document A and B
 * Output: Document A and Document B (either order)
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class PrintTwoDocuments {
    public static void main(String[] args) throws InterruptedException {
        // Each thread prints a separate document.
        Thread a = new Thread(() -> System.out.println("Document A"));
        Thread b = new Thread(() -> System.out.println("Document B"));
        a.start(); b.start(); a.join(); b.join();
    }
}
