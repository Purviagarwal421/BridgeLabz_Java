/*
 * Question: Return warehouse stock or zero if the product is missing.
 * Input: Missing product P102
 * Output: 0
 */
package Optionals;

import java.util.*;

public class ResolveWarehouseStock {
    public static void main(String[] args) {
        Map<String, Integer> stock = Map.of("P101", 25);
        // Use zero when the requested product has no stock entry.
        int quantity = Optional.ofNullable(stock.get("P102")).orElse(0);
        System.out.println(quantity);
    }
}
