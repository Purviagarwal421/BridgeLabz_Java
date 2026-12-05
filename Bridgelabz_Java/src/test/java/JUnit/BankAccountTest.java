/*
 * Question: Test Implement deposits and withdrawals with balance validation.
 * Input: deposit 100, withdraw 40
 * Expected output: 60
 */
package JUnit;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
    // Verify the normal case.
    @Test
    void normalCase() { BankAccount a = new BankAccount(); a.deposit(100); a.withdraw(40); assertEquals(60, a.getBalance()); }
    // Verify an additional or boundary case.
    @Test
    void boundaryCase() { BankAccount a = new BankAccount(); assertThrows(IllegalArgumentException.class, () -> a.withdraw(1)); }
}
