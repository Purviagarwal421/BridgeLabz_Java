/*
 * Question: Read a text file line by line using BufferedReader.
 * Input: Hello, Java on separate lines
 * Output: Hello then Java on separate lines
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class BufferedReader {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Hello\nJava\n");
            // Use the qualified name to avoid conflict with this class name.
            try (java.io.BufferedReader reader = Files.newBufferedReader(file)) {
                String line;
                while ((line = reader.readLine()) != null) {
                    System.out.println(line);
                }
            }
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
