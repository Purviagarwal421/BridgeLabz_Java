/*
 * Question: Adapt a legacy Fahrenheit sensor to a Celsius interface.
 * Input: 68 F
 * Expected output: 20.0
 */
package DesignPatterns;

import java.util.*;

public class Adapter {
    interface Sensor { double celsius(); }
    static class Legacy { double fahrenheit() { return 68; } }
    static class SensorAdapter implements Sensor {
        private final Legacy legacy = new Legacy();
        // Translate the legacy measurement into the requested unit.
        public double celsius() { return (legacy.fahrenheit() - 32) * 5 / 9; }
    }
    public static void main(String[] args) { System.out.println(new SensorAdapter().celsius()); }
}
