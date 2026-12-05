/*
 * Question: Find starting indices of three-sample windows whose sum exceeds 10.
 * Input: [1, 5, 6, 1, 0]
 * Output: [0, 1]
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class DetectRollingErrorSpikes {
    public static void main(String[] args) {
        // Stream over window start indices and filter by window total.
        List<Integer> errors = List.of(1, 5, 6, 1, 0);
        System.out.println(IntStream.range(0, errors.size()-2).filter(i -> errors.subList(i, i+3).stream().mapToInt(Integer::intValue).sum() > 10).boxed().toList());
    }
}
