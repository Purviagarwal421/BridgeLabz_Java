/*
 * Question: Write text to a file using FileWriter and read it back.
 * Input: Hello Java
 * Output: Hello Java
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class FileWriter {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            // Use try-with-resources to close the writer automatically.
            try (java.io.FileWriter writer = new java.io.FileWriter(file.toFile())) {
                writer.write("Hello Java");
            }
            System.out.println(Files.readString(file));
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
