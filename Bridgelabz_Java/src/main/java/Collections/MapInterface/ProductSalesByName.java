/*
 * Question: Aggregate total units sold for each product name.
 * Input: Pen: 5, Book: 2, Pen: 3
 * Output: {Pen=8, Book=2}
 */
package Collections.MapInterface;

import java.util.*;

public class ProductSalesByName {
    public static Map<String, Integer> totalSales(List<String> products, List<Integer> units) {
        if (products.size() != units.size()) throw new IllegalArgumentException("Size mismatch");
        Map<String, Integer> sales = new LinkedHashMap<>();
        // Accumulate units for products that appear multiple times.
        for (int i = 0; i < products.size(); i++) {
            sales.merge(products.get(i), units.get(i), Integer::sum);
        }
        return sales;
    }
    public static void main(String[] args) {
        System.out.println(totalSales(List.of("Pen", "Book", "Pen"), List.of(5, 2, 3)));
    }
}
