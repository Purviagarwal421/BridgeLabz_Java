/*
 * Question: Charge 50 for orders below 500; otherwise delivery is free.
 * Input: 499, 500
 * Expected output: 50, 0
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculateDeliveryChargeTest {
    // Implement the rule being tested.
    static int charge(int order) { if (order < 0) throw new IllegalArgumentException(); return order >= 500 ? 0 : 50; }

    // Verify typical and threshold cases.
    @Test void normalCase() { assertEquals(50, charge(499)); assertEquals(0, charge(500)); }

    // Verify additional or invalid inputs.
    @Test void boundaryCase() { assertThrows(IllegalArgumentException.class, () -> charge(-1)); }
}
