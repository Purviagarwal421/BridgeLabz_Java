/*
 * Question: Switch between addition and multiplication strategies at runtime.
 * Input: 4, 5
 * Expected output: 9 then 20
 */
package DesignPatterns;

import java.util.*;

public class Strategy {
    interface Operation { int apply(int a, int b); }
    static class Calculator {
        private Operation operation;
        Calculator(Operation operation) { this.operation = operation; }
        void setOperation(Operation operation) { this.operation = operation; }
        // Execute the current strategy without changing calculator logic.
        int calculate(int a, int b) { return operation.apply(a, b); }
    }
    public static void main(String[] args) {
        Calculator calculator = new Calculator((a, b) -> a + b);
        System.out.println(calculator.calculate(4, 5));
        calculator.setOperation((a, b) -> a * b);
        System.out.println(calculator.calculate(4, 5));
    }
}
