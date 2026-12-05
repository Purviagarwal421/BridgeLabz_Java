/*
 * Question: Extract order identifiers beginning with ORD- followed by four digits.
 * Input: ORD-1234 and ORD-5678
 * Output: [ORD-1234, ORD-5678]
 */

package RegularExpressions;

import java.util.*;
import java.util.regex.*;

public class FindOrderNumbers {
    public static List<String> findOrders(String text) {
        List<String> orders = new ArrayList<>();
        // Find each complete order identifier in the text.
        Matcher matcher = Pattern.compile("\\bORD-\\d{4}\\b").matcher(text);
        while (matcher.find()) orders.add(matcher.group());
        return orders;
    }
    public static void main(String[] args) {
        System.out.println(findOrders("ORD-1234 and ORD-5678"));
    }
}
