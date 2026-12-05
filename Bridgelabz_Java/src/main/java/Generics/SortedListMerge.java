/*
 * Question: Merge two sorted lists of comparable elements.
 * Input: [1, 4], [2, 3]
 * Output: [1, 2, 3, 4]
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class SortedListMerge {
    static <T extends Comparable<? super T>> List<T> merge(List<T> a, List<T> b) {
        List<T> result = new ArrayList<>();
        int i = 0, j = 0;
        // Select the smaller element from either list.
        while (i < a.size() && j < b.size()) {
            if (a.get(i).compareTo(b.get(j)) <= 0) result.add(a.get(i++));
            else result.add(b.get(j++));
        }
        result.addAll(a.subList(i, a.size()));
        result.addAll(b.subList(j, b.size()));
        return result;
    }
    public static void main(String[] args) {
        System.out.println(merge(List.of(1,4), List.of(2,3)));
    }
}
