/*
 * Question: Trim and lowercase an optional email, rejecting blank values.
 * Input:   USER@EXAMPLE.COM  
 * Output: user@example.com
 */
package Optionals;

import java.util.*;

public class NormalizeCustomerEmail {
    public static void main(String[] args) {
        String input = "  USER@EXAMPLE.COM  ";
        // Normalize only when a value exists.
        String email = Optional.ofNullable(input).map(String::trim)
                .filter(s -> !s.isEmpty()).map(s -> s.toLowerCase(Locale.ROOT))
                .orElse("Email unavailable");
        System.out.println(email);
    }
}
