/*
 * Question: Determine eligibility when attendance is at least 75 percent.
 * Input: 75, 74, 100
 * Expected output: true, false, true
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class AttendanceEligibilityTest {
    // Implement the rule being tested.
    static boolean eligible(int percent) { if (percent < 0 || percent > 100) throw new IllegalArgumentException(); return percent >= 75; }

    // Verify typical and threshold cases.
    @Test void normalCase() { assertTrue(eligible(75)); assertFalse(eligible(74)); assertTrue(eligible(100)); }

    // Verify additional or invalid inputs.
    @Test void boundaryCase() { assertThrows(IllegalArgumentException.class, () -> eligible(101)); }
}
