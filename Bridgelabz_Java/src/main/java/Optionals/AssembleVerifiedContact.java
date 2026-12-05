/*
 * Question: Combine a verified name and email only when both are present.
 * Input: Purvi, purvi@example.com
 * Output: Purvi <purvi@example.com>
 */
package Optionals;

import java.util.*;

public class AssembleVerifiedContact {
    public static void main(String[] args) {
        Optional<String> name = Optional.of("Purvi");
        Optional<String> email = Optional.of("purvi@example.com");
        // Combine the two values without unwrapping an empty Optional.
        String contact = name.flatMap(n -> email.map(e -> n + " <" + e + ">"))
                .orElse("Contact unavailable");
        System.out.println(contact);
    }
}
