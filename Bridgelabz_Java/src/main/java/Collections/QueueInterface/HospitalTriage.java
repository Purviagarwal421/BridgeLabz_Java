/*
 * Question: Serve patients by urgency, breaking ties by arrival order.
 * Input: A:2, B:5, C:5
 * Output: B C A
 */
package Collections.QueueInterface;

import java.util.*;

public class HospitalTriage {
    private static class Patient {
        final String name;
        final int urgency, arrival;
        Patient(String name, int urgency, int arrival) {
            this.name = name;
            this.urgency = urgency;
            this.arrival = arrival;
        }
    }
    public static void main(String[] args) {
        // Higher urgency comes first; earlier arrivals break ties.
        PriorityQueue<Patient> queue = new PriorityQueue<>(
            Comparator.comparingInt((Patient p) -> p.urgency).reversed()
                .thenComparingInt(p -> p.arrival));
        queue.offer(new Patient("A", 2, 0));
        queue.offer(new Patient("B", 5, 1));
        queue.offer(new Patient("C", 5, 2));
        StringJoiner result = new StringJoiner(" ");
        while (!queue.isEmpty()) result.add(queue.poll().name);
        System.out.println(result);
    }
}
