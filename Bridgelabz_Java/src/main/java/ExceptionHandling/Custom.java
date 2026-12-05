/*
 * Question: Create a custom exception to validate voting age.
 * Input: Age 16
 * Output: Age must be at least 18
 */
package ExceptionHandling;

public class Custom {
    static class InvalidAgeException extends Exception {
        InvalidAgeException(String message) { super(message); }
    }
    // Throw a meaningful exception when validation fails.
    static void validate(int age) throws InvalidAgeException {
        if (age < 18) throw new InvalidAgeException("Age must be at least 18");
    }
    public static void main(String[] args) {
        try { validate(16); }
        catch (InvalidAgeException e) { System.out.println(e.getMessage()); }
    }
}
