/*
 * Question: Group generic items by a key and sum their numeric values.
 * Input: apple, ant, ball
 * Output: {a=8, b=4}
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class GroupReduce {
    static <T,K> Map<K,Integer> group(List<T> items, Function<T,K> key,
                                     ToIntFunction<T> value) {
        Map<K,Integer> result = new LinkedHashMap<>();
        // Merge values belonging to the same group.
        for (T item : items) result.merge(key.apply(item), value.applyAsInt(item), Integer::sum);
        return result;
    }
    public static void main(String[] args) {
        System.out.println(group(List.of("apple","ant","ball"), s -> s.charAt(0), String::length));
    }
}
