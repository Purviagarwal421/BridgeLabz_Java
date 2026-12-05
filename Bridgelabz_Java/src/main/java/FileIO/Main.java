/*
 * Question: Demonstrate creating, writing and reading a text file.
 * Input: Java File I/O
 * Output: Java File I/O
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            // Write text to the temporary file and read it back.
            Files.writeString(file, "Java File I/O");
            System.out.println(Files.readString(file));
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
