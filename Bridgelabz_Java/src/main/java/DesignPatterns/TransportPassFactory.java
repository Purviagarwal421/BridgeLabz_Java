/*
 * Question: Create different transport passes using a factory method.
 * Input: student
 * Expected output: Student pass: 100
 */
package DesignPatterns;

import java.util.*;

public class TransportPassFactory {
    interface Pass { String description(); }
    static class StudentPass implements Pass { public String description() { return "Student pass: 100"; } }
    static class RegularPass implements Pass { public String description() { return "Regular pass: 200"; } }
    abstract static class PassFactory { abstract Pass create(); }
    // Each concrete factory creates its own pass type.
    static class StudentFactory extends PassFactory { Pass create() { return new StudentPass(); } }
    static class RegularFactory extends PassFactory { Pass create() { return new RegularPass(); } }
    public static void main(String[] args) { System.out.println(new StudentFactory().create().description()); }
}
