/*
 * Question: Apply a 10 percent discount to purchases of 1000 or more.
 * Input: 1000, 500
 * Expected output: 900, 500
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class WholePurchaseDiscountTest {
    // Apply discount only when the threshold is reached.
    static double total(double amount) {
        if(amount<0) throw new IllegalArgumentException();
        return amount>=1000?amount*0.9:amount;
    }
    @Test void threshold() { assertEquals(900.0,total(1000),0.001); assertEquals(500.0,total(500),0.001); }
    @Test void invalid() { assertThrows(IllegalArgumentException.class, () -> total(-1)); }
}
