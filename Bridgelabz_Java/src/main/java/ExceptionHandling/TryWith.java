/*
 * Question: Read text using try-with-resources and automatic resource closing.
 * Input: Hello Java
 * Output: Hello Java
 */
package ExceptionHandling;

import java.io.*;

public class TryWith {
    public static void main(String[] args) {
        // The reader is automatically closed when the block finishes.
        try (BufferedReader reader = new BufferedReader(new StringReader("Hello Java"))) {
            System.out.println(reader.readLine());
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}
