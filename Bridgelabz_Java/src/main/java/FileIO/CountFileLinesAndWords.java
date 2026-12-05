/*
 * Question: Count the lines and whitespace-separated words in a text file.
 * Input: Hello Java; Learn file IO
 * Output: Lines: 2, Words: 5
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CountFileLinesAndWords {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Hello Java\nLearn file IO\n");
            List<String> lines = Files.readAllLines(file);
            int words = 0;
            // Ignore blank lines when counting words.
            for (String line : lines) {
                if (!line.isBlank()) words += line.trim().split("\\s+").length;
            }
            System.out.println("Lines: " + lines.size() + ", Words: " + words);
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
