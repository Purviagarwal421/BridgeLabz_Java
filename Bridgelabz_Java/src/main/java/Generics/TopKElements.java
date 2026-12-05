/*
 * Question: Find the k largest comparable elements using a priority queue.
 * Input: [5, 1, 8, 3, 9], k=3
 * Output: [9, 8, 5]
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class TopKElements {
    static <T extends Comparable<? super T>> List<T> topK(List<T> items, int k) {
        if (k < 0) throw new IllegalArgumentException("Negative k");
        PriorityQueue<T> heap = new PriorityQueue<>();
        // Retain only the largest k elements in a min heap.
        for (T item : items) {
            heap.offer(item);
            if (heap.size() > k) heap.poll();
        }
        List<T> result = new ArrayList<>(heap);
        result.sort(Comparator.reverseOrder());
        return result;
    }
    public static void main(String[] args) {
        System.out.println(topK(List.of(5,1,8,3,9),3));
    }
}
