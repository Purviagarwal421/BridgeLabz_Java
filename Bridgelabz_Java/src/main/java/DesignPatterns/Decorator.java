/*
 * Question: Add milk to a coffee without changing the original coffee class.
 * Input: Coffee 50, milk 10
 * Expected output: 60
 */
package DesignPatterns;

import java.util.*;

public class Decorator {
    interface Drink { int cost(); }
    static class Coffee implements Drink { public int cost() { return 50; } }
    static class Milk implements Drink {
        private final Drink drink;
        Milk(Drink drink) { this.drink = drink; }
        // Delegate to the wrapped drink and add the extra cost.
        public int cost() { return drink.cost() + 10; }
    }
    public static void main(String[] args) { System.out.println(new Milk(new Coffee()).cost()); }
}
