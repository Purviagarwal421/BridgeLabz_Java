/*
 * Question: Store courses with numeric credit values using a bounded type.
 * Input: Java, 4
 * Output: Java: 4
 */
package Generics;

import java.util.*;
import java.util.function.*;

public class CourseType {
    // Restrict credits to numeric types.
    static class Course<T extends Number> {
        String name;
        T credits;
        Course(String name, T credits) { this.name = name; this.credits = credits; }
        public String toString() { return name + ": " + credits; }
    }
    public static void main(String[] args) {
        System.out.println(new Course<>("Java", 4));
    }
}
