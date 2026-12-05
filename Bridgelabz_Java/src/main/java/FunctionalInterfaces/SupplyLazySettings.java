/*
 * Question: Use a Supplier to compute a default setting only when needed.
 * Input: Missing setting
 * Output: Default: 30
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class SupplyLazySettings {
    public static void main(String[] args) {
        Supplier<Integer> fallback = () -> 30;
        Optional<Integer> setting = Optional.empty();
        // orElseGet invokes the supplier only when no value exists.
        System.out.println("Default: " + setting.orElseGet(fallback));
    }
}
