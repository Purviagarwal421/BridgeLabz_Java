/*
 * Question: Validate the format of a six-digit Indian PIN code.
 * Input: 600203
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class PostalCodeValidator {
    public static boolean validate(String postalCode) {
        // The first digit cannot be zero.
        return postalCode.matches("[1-9][0-9]{5}");
    }
    public static void main(String[] args) {
        System.out.println(validate("600203"));
    }
}
