/*
 * Question: Group student names by their grades.
 * Input: Aman=A, Riya=B, Neha=A
 * Output: {A=[Aman, Neha], B=[Riya]}
 */
package Collections.MapInterface;

import java.util.*;

public class GroupStudentsByGrade {
    public static Map<String, List<String>> group(Map<String, String> grades) {
        Map<String, List<String>> result = new LinkedHashMap<>();
        // Create a list for each grade and append student names.
        grades.forEach((name, grade) ->
                result.computeIfAbsent(grade, k -> new ArrayList<>()).add(name));
        return result;
    }
    public static void main(String[] args) {
        Map<String, String> grades = new LinkedHashMap<>();
        grades.put("Aman", "A");
        grades.put("Riya", "B");
        grades.put("Neha", "A");
        System.out.println(group(grades));
    }
}
