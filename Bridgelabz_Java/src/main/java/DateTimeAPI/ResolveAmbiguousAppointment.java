/*
 * Question: Resolve an ambiguous local appointment during the autumn DST overlap by choosing the later offset.
 * Input: New York, 2026-11-01 01:30
 * Output: 2026-11-01T01:30-05:00[America/New_York]
 */
package DateTimeAPI;

import java.time.*;
import java.util.*;

public class ResolveAmbiguousAppointment {
    public static void main(String[] args) {
        ZoneId zone = ZoneId.of("America/New_York");
        LocalDateTime appointment = LocalDateTime.of(2026, 11, 1, 1, 30);
        // During the overlap, explicitly select the later valid offset.
        ZonedDateTime resolved = appointment.atZone(zone).withLaterOffsetAtOverlap();
        System.out.println(resolved);
    }
}
