/*
 * Question: Calculate total attendance for each department.
 * Input: CSE: 20, ECE: 15, CSE: 10
 * Output: {CSE=30, ECE=15}
 */
package Collections.MapInterface;

import java.util.*;

public class DepartmentAttendanceTotals {
    public static Map<String, Integer> totals(List<String> departments, List<Integer> counts) {
        if (departments.size() != counts.size()) throw new IllegalArgumentException("Size mismatch");
        Map<String, Integer> result = new LinkedHashMap<>();
        // Add each attendance count to the department's running total.
        for (int i = 0; i < departments.size(); i++) {
            result.merge(departments.get(i), counts.get(i), Integer::sum);
        }
        return result;
    }
    public static void main(String[] args) {
        System.out.println(totals(List.of("CSE", "ECE", "CSE"), List.of(20, 15, 10)));
    }
}
