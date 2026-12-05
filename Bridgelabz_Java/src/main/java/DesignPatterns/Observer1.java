/*
 * Question: Notify registered observers when an order changes status.
 * Input: SHIPPED
 * Expected output: Customer: SHIPPED
 */
package DesignPatterns;

import java.util.*;

public class Observer1 {
    interface Observer { void update(String status); }
    static class Order {
        private final List<Observer> observers = new ArrayList<>();
        private String status;
        void subscribe(Observer observer) { observers.add(observer); }
        void setStatus(String status) {
            this.status = status;
            // Broadcast the new status to each registered observer.
            for (Observer observer : observers) observer.update(this.status);
        }
    }
    public static void main(String[] args) {
        Order order = new Order();
        order.subscribe(status -> System.out.println("Customer: " + status));
        order.setStatus("SHIPPED");
    }
}
