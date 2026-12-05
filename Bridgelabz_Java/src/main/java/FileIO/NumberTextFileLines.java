/*
 * Question: Display each line of a text file with its line number.
 * Input: Apple; Mango
 * Output: 1: Apple then 2: Mango
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class NumberTextFileLines {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Apple\nMango\n");
            int number = 1;
            // Increment the line number after printing each line.
            for (String line : Files.readAllLines(file)) {
                System.out.println(number++ + ": " + line);
            }
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
