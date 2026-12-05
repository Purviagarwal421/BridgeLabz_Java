/*
 * Question: Implement common string operations.
 * Input: Java
 * Expected output: 4, avaJ
 */
package JUnit;

public class StringService {
    // Return string length and reverse its characters.
    public int length(String s) { return s.length(); }
    public String reverse(String s) { return new StringBuilder(s).reverse().toString(); }
    public String upper(String s) { return s.toUpperCase(java.util.Locale.ROOT); }
}
