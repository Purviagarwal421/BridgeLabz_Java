/*
 * Question: Use a cached quote or lazily calculate a replacement.
 * Input: Cached quote: 250
 * Output: 250
 */
package Optionals;

import java.util.*;

public class ChooseCachedQuote {
    public static void main(String[] args) {
        Optional<Integer> cached = Optional.of(250);
        // The supplier runs only when the cached quote is absent.
        int quote = cached.orElseGet(() -> 300);
        System.out.println(quote);
    }
}
