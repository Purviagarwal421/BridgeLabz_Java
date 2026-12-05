/*
 * Question: Adapt marks out of 50 into a percentage interface.
 * Input: 40 out of 50
 * Expected output: 80.0
 */
package DesignPatterns;

import java.util.*;

public class SchoolMarksAdapter {
    interface Percentage { double percentage(); }
    static class SchoolMarks { int marks() { return 40; } int maximum() { return 50; } }
    static class MarksAdapter implements Percentage {
        private final SchoolMarks marks;
        MarksAdapter(SchoolMarks marks) { this.marks = marks; }
        // Convert the legacy marks format to a percentage.
        public double percentage() { return 100.0 * marks.marks() / marks.maximum(); }
    }
    public static void main(String[] args) { System.out.println(new MarksAdapter(new SchoolMarks()).percentage()); }
}
