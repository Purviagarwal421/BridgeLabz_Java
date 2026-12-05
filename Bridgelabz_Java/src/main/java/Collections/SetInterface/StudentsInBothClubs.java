/*
 * Question: Given two sets of students belonging to
 * different clubs, find the students who are members
 * of both clubs.
 *
 * Input:
 * Coding Club: [Aman, Riya, Neha, Rahul]
 * Sports Club: [Riya, Rahul, Priya, Karan]
 *
 * Output: [Rahul, Riya]
 */

package Collections.SetInterface;

import java.util.*;

public class StudentsInBothClubs {

    // Method to find students belonging to both clubs
    public static Set<String> findCommonStudents(
            Set<String> codingClub,
            Set<String> sportsClub) {

        // Create a copy of the coding club members
        Set<String> common = new TreeSet<>(codingClub);

        // Retain only students present in both clubs
        common.retainAll(sportsClub);

        return common;
    }

    public static void main(String[] args) {

        // Initialize coding club members
        Set<String> codingClub =
                Set.of("Aman", "Riya", "Neha", "Rahul");

        // Initialize sports club members
        Set<String> sportsClub =
                Set.of("Riya", "Rahul", "Priya", "Karan");

        // Display students belonging to both clubs
        System.out.println(
                findCommonStudents(codingClub, sportsClub));
    }
}