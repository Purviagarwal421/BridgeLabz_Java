/*
 * Question: Validate a username using combined predicates.
 * Input: purvi_24
 * Output: true
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class ComposeUsernameValidation {
    public static void main(String[] args) {
        Predicate<String> length = s -> s.length() >= 5 && s.length() <= 15;
        Predicate<String> format = s -> s.matches("[A-Za-z][A-Za-z0-9_]*");
        // Both validation rules must pass.
        System.out.println(length.and(format).test("purvi_24"));
    }
}
