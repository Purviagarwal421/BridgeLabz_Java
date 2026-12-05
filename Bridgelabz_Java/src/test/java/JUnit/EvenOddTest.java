/*
 * Question: Test Determine whether a number is even.
 * Input: 4, 3
 * Expected output: true, false
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class EvenOddTest {
    // Verify the normal case.
    @Test
    void normalCase() { assertTrue(new EvenOdd().isEven(4)); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertFalse(new EvenOdd().isEven(3)); assertTrue(new EvenOdd().isEven(0)); }
}
