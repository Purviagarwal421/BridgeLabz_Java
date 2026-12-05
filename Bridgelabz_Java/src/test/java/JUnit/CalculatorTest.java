/*
 * Question: Test Implement arithmetic operations.
 * Input: 6, 2
 * Expected output: 8, 4, 12, 3
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    // Verify the normal case.
    @Test
    void normalCase() { Calculator c = new Calculator(); assertEquals(8,c.add(6,2)); assertEquals(4,c.subtract(6,2)); assertEquals(12,c.multiply(6,2)); assertEquals(3,c.divide(6,2)); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertThrows(ArithmeticException.class, () -> new Calculator().divide(1,0)); }
}
