/*
 * Question: Test Implement common string operations.
 * Input: Java
 * Expected output: 4, avaJ
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class StringServiceTest {
    // Verify the normal case.
    @Test
    void normalCase() { StringService s = new StringService(); assertEquals(4,s.length("Java")); assertEquals("avaJ",s.reverse("Java")); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertEquals("JAVA",new StringService().upper("Java")); assertEquals("",new StringService().reverse("")); }
}
