/*
 * Question: Parse a timeout and accept only values between 1 and 60 seconds.
 * Input: 30
 * Output: 30
 */
package Optionals;

import java.util.*;

public class ParseBoundedTimeout {
    private static Optional<Integer> parse(String text) {
        try { return Optional.of(Integer.parseInt(text)); }
        catch (NumberFormatException e) { return Optional.empty(); }
    }
    public static void main(String[] args) {
        // Invalid or missing text becomes an empty Optional.
        int timeout = Optional.ofNullable("30").flatMap(ParseBoundedTimeout::parse)
                .filter(n -> n >= 1 && n <= 60).orElse(10);
        System.out.println(timeout);
    }
}
