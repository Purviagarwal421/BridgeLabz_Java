/*
 * Question: Build an invoice line using a BiFunction of item and quantity.
 * Input: Pen, 3 (unit price 10)
 * Output: Pen: 30
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class BuildInvoiceLine {
    public static void main(String[] args) {
        BiFunction<String,Integer,String> invoice = (name, qty) -> name + ": " + qty * 10;
        // Supply both arguments to construct the invoice.
        System.out.println(invoice.apply("Pen", 3));
    }
}
