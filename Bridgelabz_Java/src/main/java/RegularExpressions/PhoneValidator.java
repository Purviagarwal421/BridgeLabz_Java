/*
 * Question: Validate a 10-digit Indian mobile number beginning with 6, 7, 8 or 9.
 * Input: 9876543210
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class PhoneValidator {
    public static boolean validate(String phone) {
        // Require a valid starting digit and exactly nine more digits.
        return phone.matches("[6-9][0-9]{9}");
    }
    public static void main(String[] args) {
        System.out.println(validate("9876543210"));
    }
}
