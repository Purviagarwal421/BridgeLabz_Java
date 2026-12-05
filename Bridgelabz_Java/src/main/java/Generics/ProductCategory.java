/*
 * Question: Create a generic category that stores products of one type.
 * Input: Books: Java, SQL
 * Output: [Java, SQL]
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class ProductCategory {
    static class Category<T> {
        private final List<T> items = new ArrayList<>();
        // Only items of the declared type can be added.
        void add(T item) { items.add(item); }
        List<T> getItems() { return new ArrayList<>(items); }
    }
    public static void main(String[] args) {
        Category<String> books = new Category<>();
        books.add("Java"); books.add("SQL");
        System.out.println(books.getItems());
    }
}
