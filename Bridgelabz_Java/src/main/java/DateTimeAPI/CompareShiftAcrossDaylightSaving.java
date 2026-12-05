/*
 * Question: Calculate actual elapsed hours across a daylight-saving transition.
 * Input: New York, 2026-03-08 00:00 to 08:00
 * Output: 7
 */
package DateTimeAPI;

import java.time.*;
import java.util.*;

public class CompareShiftAcrossDaylightSaving {
    public static void main(String[] args) {
        ZoneId zone = ZoneId.of("America/New_York");
        ZonedDateTime start = LocalDateTime.of(2026, 3, 8, 0, 0).atZone(zone);
        ZonedDateTime end = LocalDateTime.of(2026, 3, 8, 8, 0).atZone(zone);
        // Duration measures elapsed time, including the DST transition.
        System.out.println(Duration.between(start, end).toHours());
    }
}
