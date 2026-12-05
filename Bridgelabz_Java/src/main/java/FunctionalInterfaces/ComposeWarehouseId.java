/*
 * Question: Compose functions to normalize a warehouse name and add a prefix.
 * Input:  north 
 * Output: WH-NORTH
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ComposeWarehouseId {
    public static void main(String[] args) {
        Function<String,String> normalize = s -> s.trim().toUpperCase(Locale.ROOT);
        Function<String,String> prefix = s -> "WH-" + s;
        // Normalize before adding the identifier prefix.
        System.out.println(prefix.compose(normalize).apply(" north "));
    }
}
