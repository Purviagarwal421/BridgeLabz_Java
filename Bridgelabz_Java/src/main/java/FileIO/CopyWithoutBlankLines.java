/*
 * Question: Copy nonblank lines from one text file to another.
 * Input: A, blank line, B
 * Output: [A, B]
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class CopyWithoutBlankLines {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "A\n  \nB\n");
            Path destination = Files.createTempFile("copy-", ".txt");
            try {
                // Keep only lines containing non-whitespace characters.
                List<String> result = new ArrayList<>();
                for (String line : Files.readAllLines(file)) {
                    if (!line.isBlank()) result.add(line);
                }
                Files.write(destination, result);
                System.out.println(Files.readAllLines(destination));
            } finally {
                Files.deleteIfExists(destination);
            }
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
