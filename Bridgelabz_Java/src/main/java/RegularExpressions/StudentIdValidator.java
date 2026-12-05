/*
 * Question: Validate a sample student ID with STU followed by four digits.
 * Input: STU1234
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class StudentIdValidator {
    public static boolean validate(String id) {
        // Match the prefix and exactly four digits.
        return id.matches("STU[0-9]{4}");
    }
    public static void main(String[] args) {
        System.out.println(validate("STU1234"));
    }
}
