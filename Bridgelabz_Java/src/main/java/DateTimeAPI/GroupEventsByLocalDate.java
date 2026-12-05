/*
 * Question: Group UTC event timestamps by their local date in India.
 * Input: 2026-12-04T20:00:00Z, 2026-12-05T01:00:00Z
 * Output: {2026-12-05=2}
 */
package DateTimeAPI;

import java.time.*;
import java.util.*;

public class GroupEventsByLocalDate {
    public static void main(String[] args) {
        ZoneId zone = ZoneId.of("Asia/Kolkata");
        List<Instant> events = List.of(Instant.parse("2026-12-04T20:00:00Z"), Instant.parse("2026-12-05T01:00:00Z"));
        Map<LocalDate, Integer> counts = new TreeMap<>();
        // Convert each instant to the destination time zone before grouping.
        for (Instant event : events) counts.merge(event.atZone(zone).toLocalDate(), 1, Integer::sum);
        System.out.println(counts);
    }
}
