/*
 * Question: Validate a username of 5 to 15 characters, starting with a letter and containing only letters, digits or underscores.
 * Input: java_user1
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class UsernameFormatValidator {
    public static boolean validate(String username) {
        // Match the initial letter and the remaining allowed characters.
        return username.matches("[A-Za-z][A-Za-z0-9_]{4,14}");
    }
    public static void main(String[] args) {
        System.out.println(validate("java_user1"));
    }
}
