/*
 * Question: Test Check if a string is a palindrome, ignoring case.
 * Input: Madam
 * Expected output: true
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PalindromeCheckerTest {
    // Verify the normal case.
    @Test
    void normalCase() { assertTrue(new PalindromeChecker().isPalindrome("Madam")); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertFalse(new PalindromeChecker().isPalindrome("Java")); }
}
