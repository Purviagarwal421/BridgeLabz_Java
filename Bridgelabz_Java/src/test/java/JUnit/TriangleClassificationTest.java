/*
 * Question: Classify valid triangles by their side lengths.
 * Input: 3,3,3; 3,4,5
 * Expected output: Equilateral; Scalene
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TriangleClassificationTest {
    // Check triangle inequality before comparing sides.
    static String classify(int a,int b,int c) {
        if(a<=0 || b<=0 || c<=0 || (long)a+b<=c || (long)a+c<=b || (long)b+c<=a) return "Invalid";
        if(a==b && b==c) return "Equilateral";
        if(a==b || b==c || a==c) return "Isosceles";
        return "Scalene";
    }
    @Test void types() { assertEquals("Equilateral",classify(3,3,3)); assertEquals("Scalene",classify(3,4,5)); assertEquals("Isosceles",classify(3,3,4)); }
    @Test void invalid() { assertEquals("Invalid",classify(1,2,3)); }
}
