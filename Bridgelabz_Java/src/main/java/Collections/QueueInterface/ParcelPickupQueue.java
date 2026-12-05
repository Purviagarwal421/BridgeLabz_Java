/*
 * Question: Process parcel pickups in FIFO order.
 * Input: P101, P102, P103
 * Output: [P101, P102, P103]
 */
package Collections.QueueInterface;

import java.util.*;

public class ParcelPickupQueue {
    public static void main(String[] args) {
        Queue<String> parcels = new ArrayDeque<>();
        // Register parcels in arrival order.
        parcels.offer("P101");
        parcels.offer("P102");
        parcels.offer("P103");
        List<String> collected = new ArrayList<>();
        // Process the oldest pending parcel first.
        while (!parcels.isEmpty()) collected.add(parcels.poll());
        System.out.println(collected);
    }
}
