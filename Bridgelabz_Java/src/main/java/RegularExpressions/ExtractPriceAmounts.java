/*
 * Question: Extract dollar prices with exactly two decimal places.
 * Input: Pen $2.50, Book $12.99
 * Output: [2.50, 12.99]
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class ExtractPriceAmounts {
    public static List<String> extract(String text) {
        List<String> prices = new ArrayList<>();
        // Capture the amount following each dollar sign.
        Matcher matcher = Pattern.compile("\\$(\\d+\\.\\d{2})(?!\\d)").matcher(text);
        while (matcher.find()) prices.add(matcher.group(1));
        return prices;
    }
    public static void main(String[] args) {
        System.out.println(extract("Pen $2.50, Book $12.99"));
    }
}
