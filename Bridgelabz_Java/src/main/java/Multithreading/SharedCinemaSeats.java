/*
 * Question: Prevent overbooking when two customers request two seats each and only three seats exist.
 * Input: 3 seats; two requests of 2
 * Output: Remaining seats: 1
 */
package Multithreading;

import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SharedCinemaSeats {
    private int seats = 3;
    // Check and update the seat count under the same lock.
    synchronized boolean book(int amount) {
        if (amount <= 0 || amount > seats) return false;
        seats -= amount;
        return true;
    }
    public static void main(String[] args) throws InterruptedException {
        SharedCinemaSeats cinema = new SharedCinemaSeats();
        // Both customers access the same synchronized booking method.
        Thread a = new Thread(() -> cinema.book(2));
        Thread b = new Thread(() -> cinema.book(2));
        a.start(); b.start(); a.join(); b.join();
        System.out.println("Remaining seats: " + cinema.seats);
    }
}
