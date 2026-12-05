/*
 * Question: Sort products by ascending price.
 * Input: Book:50, Pen:10
 * Output: [Pen, Book]
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class SortProductsByPriceStream {
    record Product(String name, int price) {}

    public static void main(String[] args) {
        // Sort by price and extract product names.
        System.out.println(List.of(new Product("Book", 50), new Product("Pen", 10)).stream().sorted(Comparator.comparingInt(Product::price)).map(Product::name).toList());
    }
}
