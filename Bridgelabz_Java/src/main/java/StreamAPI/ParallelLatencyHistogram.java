/*
 * Question: Group latency measurements into 100 ms buckets in parallel.
 * Input: [20, 150, 170, 220]
 * Output: {0=1, 100=2, 200=1}
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class ParallelLatencyHistogram {
    public static void main(String[] args) {
        // Use a concurrent collector for parallel grouping.
        Map<Integer,Long> counts = List.of(20, 150, 170, 220).parallelStream().collect(Collectors.groupingByConcurrent(n -> n / 100 * 100, Collectors.counting()));
        System.out.println(new TreeMap<>(counts));
    }
}
