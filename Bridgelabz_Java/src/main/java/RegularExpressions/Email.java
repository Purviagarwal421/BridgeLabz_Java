/*
 * Question: Validate a basic email address.
 * Input: student@example.com
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class Email {
    public static boolean validate(String email) {
        // Match a local part, domain and alphabetic extension.
        return email.matches("[A-Za-z0-9._%+-]+@[A-Za-z0-9-]+(?:\\.[A-Za-z0-9-]+)*\\.[A-Za-z]{2,}");
    }
    public static void main(String[] args) {
        System.out.println(validate("student@example.com"));
    }
}
