/*
 * Question: Demonstrate basic JUnit assertions.
 * Input: 2 + 3
 * Expected output: 5
 */
package JUnit;

import static org.junit.jupiter.api.Assertions.*;

public class Test {
    // Use the fully qualified annotation to avoid a class name conflict.
    @org.junit.jupiter.api.Test
    void basicAssertions() { assertEquals(5,2+3); assertTrue(5>3); assertNotNull("Java"); }
}
