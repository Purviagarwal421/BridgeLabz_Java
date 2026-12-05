/*
 * Question: Throw a custom exception when a withdrawal exceeds the balance.
 * Input: Balance 1000, withdrawal 1500
 * Output: Insufficient balance
 */
package ExceptionHandling;

public class Bank {
    static class InsufficientBalanceException extends Exception {
        InsufficientBalanceException(String message) { super(message); }
    }
    private int balance = 1000;
    // Validate the amount before changing the balance.
    void withdraw(int amount) throws InsufficientBalanceException {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        if (amount > balance) throw new InsufficientBalanceException("Insufficient balance");
        balance -= amount;
    }
    public static void main(String[] args) {
        try { new Bank().withdraw(1500); }
        catch (InsufficientBalanceException e) { System.out.println(e.getMessage()); }
    }
}
