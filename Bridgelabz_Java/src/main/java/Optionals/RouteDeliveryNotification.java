/*
 * Question: Send a notification when a contact exists, otherwise report missing contact.
 * Input: customer@example.com
 * Output: Notify: customer@example.com
 */
package Optionals;

import java.util.*;

public class RouteDeliveryNotification {
    public static void main(String[] args) {
        Optional<String> contact = Optional.of("customer@example.com");
        // Handle both present and absent values explicitly.
        contact.ifPresentOrElse(email -> System.out.println("Notify: " + email),
                () -> System.out.println("No contact available"));
    }
}
