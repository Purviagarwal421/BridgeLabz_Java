/*
 * Question: Find the highest-priced product in each category.
 * Input: Books: A=50, B=70; Food: C=20
 * Output: {Books=B, Food=C}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class TopProductsByCategory {
    record Product(String category, String name, int price) {}

    public static void main(String[] args) {
        // Group by category and select the highest-priced product in each group.
        List<Product> products = List.of(new Product("Books", "A", 50), new Product("Books", "B", 70), new Product("Food", "C", 20));
        System.out.println((Object) products.stream().collect(Collectors.groupingBy(Product::category, TreeMap::new, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingInt(Product::price)), p -> p.orElseThrow().name()))));
    }
}
