/*
 * Question: Test Find the largest of three integers.
 * Input: 2, 9, 4
 * Expected output: 9
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MaximumNumberTest {
    // Verify the normal case.
    @Test
    void normalCase() { assertEquals(9,new MaximumNumber().max(2,9,4)); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertEquals(-1,new MaximumNumber().max(-5,-1,-3)); }
}
