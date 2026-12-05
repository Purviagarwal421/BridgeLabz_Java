/*
 * Question: Replace runs of spaces, dots and hyphens in a phone number with one hyphen.
 * Input: 98765  43210
 * Output: 98765-43210
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class NormalizePhoneSeparators {
    public static String normalize(String phone) {
        // Collapse consecutive separators to a single hyphen.
        return phone.trim().replaceAll("[\\s.-]+", "-");
    }
    public static void main(String[] args) {
        System.out.println(normalize("98765  43210"));
    }
}
