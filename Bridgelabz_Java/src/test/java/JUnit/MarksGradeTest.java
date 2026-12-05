/*
 * Question: Classify marks into grades A (90+), B (75+), C (60+), D (40+) and F.
 * Input: 95, 75, 39
 * Expected output: A, B, F
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class MarksGradeTest {
    // Validate the range before assigning a grade.
    static String grade(int marks) {
        if (marks < 0 || marks > 100) throw new IllegalArgumentException();
        return marks>=90?"A":marks>=75?"B":marks>=60?"C":marks>=40?"D":"F";
    }
    @Test void grades() { assertEquals("A",grade(95)); assertEquals("B",grade(75)); assertEquals("F",grade(39)); }
    @Test void invalid() { assertThrows(IllegalArgumentException.class, () -> grade(101)); }
}
