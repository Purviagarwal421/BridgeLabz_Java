/*
 * Question: Check if a string is a palindrome, ignoring case.
 * Input: Madam
 * Expected output: true
 */
package JUnit;

public class PalindromeChecker {
    // Compare the normalized string with its reverse.
    public boolean isPalindrome(String s) {
        String value = s.toLowerCase(java.util.Locale.ROOT);
        return value.equals(new StringBuilder(value).reverse().toString());
    }
}
