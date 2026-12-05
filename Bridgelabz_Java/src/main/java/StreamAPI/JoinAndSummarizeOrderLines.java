/*
 * Question: Join order lines with product prices and sum the cost by order.
 * Input: O1: pen x2, book x1; prices 10, 50
 * Output: {O1=70}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class JoinAndSummarizeOrderLines {
    record Line(String order, String product, int quantity) {}

    public static void main(String[] args) {
        // Join each line to its price and sum by order.
        Map<String,Integer> prices = Map.of("pen", 10, "book", 50);
        List<Line> lines = List.of(new Line("O1", "pen", 2), new Line("O1", "book", 1));
        System.out.println((Object) lines.stream().collect(Collectors.groupingBy(Line::order, TreeMap::new, Collectors.summingInt(l -> prices.get(l.product()) * l.quantity()))));
    }
}
