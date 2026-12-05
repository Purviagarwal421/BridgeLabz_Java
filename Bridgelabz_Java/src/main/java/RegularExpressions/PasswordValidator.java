/*
 * Question: Check for at least eight characters, uppercase, lowercase, digit and special character, without whitespace.
 * Input: Java@123
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class PasswordValidator {
    public static boolean validate(String password) {
        // Lookaheads check each required character category.
        return password.matches("(?=.*[A-Z])(?=.*[a-z])(?=.*\\d)(?=.*[^A-Za-z0-9\\s])\\S{8,}");
    }
    public static void main(String[] args) {
        System.out.println(validate("Java@123"));
    }
}
