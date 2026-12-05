/*
 * Question: Calculate delivery fees using interchangeable pricing strategies.
 * Input: 5 km, express rate 20
 * Expected output: 100
 */
package DesignPatterns;

import java.util.*;

public class DeliveryFeeStrategy {
    interface Fee { int calculate(int distance); }
    static class Standard implements Fee { public int calculate(int d) { return d * 10; } }
    static class Express implements Fee { public int calculate(int d) { return d * 20; } }
    static int delivery(int distance, Fee strategy) {
        // Delegate pricing to the selected strategy.
        return strategy.calculate(distance);
    }
    public static void main(String[] args) { System.out.println(delivery(5, new Express())); }
}
