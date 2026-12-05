/*
 * Question: Store shipping policies as functions and select one by name.
 * Input: express, 500
 * Output: 100
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RegisterShippingPolicy {
    public static void main(String[] args) {
        Map<String, IntUnaryOperator> policies = new HashMap<>();
        // Register standard and express fee calculations.
        policies.put("standard", amount -> amount / 10);
        policies.put("express", amount -> amount / 5);
        System.out.println(policies.get("express").applyAsInt(500));
    }
}
