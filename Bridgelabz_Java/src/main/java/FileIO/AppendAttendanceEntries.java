/*
 * Question: Append an attendance entry to a text file.
 * Input: Aman, then Riya
 * Output: [Aman, Riya]
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class AppendAttendanceEntries {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Aman\n");
            // Append rather than overwrite the existing entry.
            Files.writeString(file, "Riya\n", StandardOpenOption.APPEND);
            System.out.println(Files.readAllLines(file));
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
