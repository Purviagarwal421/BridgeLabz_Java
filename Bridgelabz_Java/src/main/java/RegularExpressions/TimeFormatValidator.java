/*
 * Question: Validate a 24-hour time in HH:mm format.
 * Input: 23:59
 * Output: true
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class TimeFormatValidator {
    public static boolean validate(String time) {
        // Hours range from 00 to 23 and minutes from 00 to 59.
        return time.matches("(?:[01][0-9]|2[0-3]):[0-5][0-9]");
    }
    public static void main(String[] args) {
        System.out.println(validate("23:59"));
    }
}
