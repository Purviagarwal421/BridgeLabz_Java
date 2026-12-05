/*
 * Question: Find a registered device or throw an exception if it is missing.
 * Input: D101
 * Output: Laptop
 */
package Optionals;

import java.util.*;

public class RequireRegisteredDevice {
    public static void main(String[] args) {
        Map<String, String> devices = Map.of("D101", "Laptop");
        // Reject unknown device identifiers explicitly.
        String device = Optional.ofNullable(devices.get("D101"))
                .orElseThrow(() -> new IllegalArgumentException("Unknown device"));
        System.out.println(device);
    }
}
