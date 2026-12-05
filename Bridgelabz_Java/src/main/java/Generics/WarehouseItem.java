/*
 * Question: Manage inventory items with a generic identifier type.
 * Input: SKU101, quantity 5, add 3
 * Output: SKU101: 8
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class WarehouseItem {
    static class Item<T> {
        private final T id;
        private int quantity;
        Item(T id, int quantity) {
            if (quantity < 0) throw new IllegalArgumentException("Negative quantity");
            this.id = id; this.quantity = quantity;
        }
        // Add stock without changing the identifier type.
        void addStock(int count) {
            if (count < 0) throw new IllegalArgumentException("Negative count");
            quantity += count;
        }
        public String toString() { return id + ": " + quantity; }
    }
    public static void main(String[] args) {
        Item<String> item = new Item<>("SKU101",5);
        item.addStock(3);
        System.out.println(item);
    }
}
