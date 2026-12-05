/*
 * Question: Count vowels in a string without case sensitivity.
 * Input: Java, SKY
 * Expected output: 2, 0
 */
package TDD;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CountVowelsTest {
    // Implement the rule being tested.
    static int count(String text) { return (int) text.toLowerCase(java.util.Locale.ROOT).chars().filter(c -> "aeiou".indexOf(c) >= 0).count(); }

    // Verify typical and threshold cases.
    @Test void normalCase() { assertEquals(2, count("Java")); assertEquals(0, count("SKY")); }

    // Verify additional or invalid inputs.
    @Test void boundaryCase() { assertEquals(0, count("")); assertEquals(5, count("AEIOU")); }
}
