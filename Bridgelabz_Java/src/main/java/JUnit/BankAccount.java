/*
 * Question: Implement deposits and withdrawals with balance validation.
 * Input: deposit 100, withdraw 40
 * Expected output: 60
 */
package JUnit;

public class BankAccount {
    private int balance;
    public int getBalance() { return balance; }
    public void deposit(int amount) {
        // Reject invalid deposits and update the balance.
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        balance += amount;
    }
    public void withdraw(int amount) {
        // Prevent overdrafts and invalid withdrawals.
        if (amount <= 0 || amount > balance) throw new IllegalArgumentException("Invalid withdrawal");
        balance -= amount;
    }
}
