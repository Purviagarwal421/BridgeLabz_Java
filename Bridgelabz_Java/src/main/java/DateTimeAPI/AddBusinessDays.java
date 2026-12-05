/*
 * Question: Add three business days to a Friday, skipping weekends.
 * Input: 2026-12-04, 3
 * Output: 2026-12-09
 */
package DateTimeAPI;

import java.time.*;
import java.util.*;

public class AddBusinessDays {
    public static void main(String[] args) {
        LocalDate date = LocalDate.of(2026, 12, 4);
        int remaining = 3;
        // Advance one day at a time, counting only weekdays.
        while (remaining > 0) {
            date = date.plusDays(1);
            DayOfWeek day = date.getDayOfWeek();
            if (day != DayOfWeek.SATURDAY && day != DayOfWeek.SUNDAY) remaining--;
        }
        System.out.println(date);
    }
}
