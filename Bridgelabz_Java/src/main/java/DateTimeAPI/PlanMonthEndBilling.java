/*
 * Question: Generate the last day of each of three consecutive billing months.
 * Input: January 2026, 3 months
 * Output: 2026-01-31, 2026-02-28, 2026-03-31
 */
package DateTimeAPI;

import java.time.*;
import java.util.*;

public class PlanMonthEndBilling {
    public static void main(String[] args) {
        YearMonth month = YearMonth.of(2026, 1);
        StringJoiner dates = new StringJoiner(", ");
        // YearMonth handles varying month lengths and leap years.
        for (int i = 0; i < 3; i++) dates.add(month.plusMonths(i).atEndOfMonth().toString());
        System.out.println(dates);
    }
}
