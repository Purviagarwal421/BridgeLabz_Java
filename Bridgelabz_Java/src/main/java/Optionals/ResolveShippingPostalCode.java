/*
 * Question: Resolve an optional address to its optional postal code.
 * Input: Address A101, postal code 600203
 * Output: 600203
 */
package Optionals;

import java.util.*;

public class ResolveShippingPostalCode {
    public static void main(String[] args) {
        Map<String, String> postalCodes = Map.of("A101", "600203");
        Optional<String> address = Optional.of("A101");
        // flatMap avoids creating a nested Optional.
        String postal = address.flatMap(id -> Optional.ofNullable(postalCodes.get(id)))
                .orElse("Unknown postal code");
        System.out.println(postal);
    }
}
