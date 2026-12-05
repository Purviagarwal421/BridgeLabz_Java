/*
 * Question: Join two maps on matching keys using generic value types.
 * Input: {1=A, 2=B}, {2=90}
 * Output: [B:90]
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class GenericHashJoin {
    static <K,A,B,R> List<R> join(Map<K,A> left, Map<K,B> right,
                                 BiFunction<A,B,R> combine) {
        List<R> result = new ArrayList<>();
        // Match entries using the shared key.
        left.forEach((key, value) -> {
            if (right.containsKey(key)) result.add(combine.apply(value, right.get(key)));
        });
        return result;
    }
    public static void main(String[] args) {
        System.out.println(join(Map.of(1,"A",2,"B"), Map.of(2,90), (a,b) -> a+":"+b));
    }
}
