/*
 * Question: Extract names of students scoring at least 40.
 * Input: Aman: 50, Riya: 30
 * Output: [Aman]
 */
package StreamAPI;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

public class PassingStudentNames {
    record Student(String name, int marks) {}

    public static void main(String[] args) {
        // Filter students and map to their names.
        System.out.println(List.of(new Student("Aman", 50), new Student("Riya", 30)).stream().filter(s -> s.marks() >= 40).map(Student::name).toList());
    }
}
