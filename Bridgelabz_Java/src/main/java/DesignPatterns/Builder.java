/*
 * Question: Construct an immutable computer with optional RAM using a builder.
 * Input: Laptop, 16 GB
 * Expected output: Laptop: 16 GB
 */
package DesignPatterns;

import java.util.*;

public class Builder {
    static class Computer {
        final String name; final int ram;
        private Computer(ComputerBuilder b) { name = b.name; ram = b.ram; }
        static class ComputerBuilder {
            final String name; int ram = 8;
            ComputerBuilder(String name) { this.name = name; }
            // Return the builder to support chained calls.
            ComputerBuilder ram(int ram) { this.ram = ram; return this; }
            Computer build() { return new Computer(this); }
        }
    }
    public static void main(String[] args) {
        Computer c = new Computer.ComputerBuilder("Laptop").ram(16).build();
        System.out.println(c.name + ": " + c.ram + " GB");
    }
}
