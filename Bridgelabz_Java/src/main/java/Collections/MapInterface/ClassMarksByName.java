/*
 * Question: Store student marks by name and retrieve a student’s marks.
 * Input: Aman=85, Riya=92; lookup Riya
 * Output: 92
 */
package Collections.MapInterface;

import java.util.*;

public class ClassMarksByName {
    public static void main(String[] args) {
        Map<String, Integer> marks = new LinkedHashMap<>();
        // Store each student's name and marks.
        marks.put("Aman", 85);
        marks.put("Riya", 92);
        // Retrieve marks using the student's name as the key.
        System.out.println(marks.get("Riya"));
    }
}
