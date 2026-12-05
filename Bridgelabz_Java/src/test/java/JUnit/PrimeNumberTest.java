/*
 * Question: Test Check whether an integer is prime.
 * Input: 7, 9
 * Expected output: true, false
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class PrimeNumberTest {
    // Verify the normal case.
    @Test
    void normalCase() { assertTrue(new PrimeNumber().isPrime(7)); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { assertFalse(new PrimeNumber().isPrime(9)); assertFalse(new PrimeNumber().isPrime(1)); }
}
