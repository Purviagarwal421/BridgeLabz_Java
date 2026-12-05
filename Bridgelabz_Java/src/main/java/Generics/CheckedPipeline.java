/*
 * Question: Apply type-safe transformations to a value.
 * Input: "java"
 * Output: 4
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class CheckedPipeline {
    // Apply a transformation without losing type information.
    static <T,R> R apply(T value, Function<T,R> operation) {
        return operation.apply(value);
    }
    public static void main(String[] args) {
        System.out.println(apply("java", String::length));
    }
}
