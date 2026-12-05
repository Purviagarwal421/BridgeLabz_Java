/*
 * Question: Find the longest line in a file.
 * Input: Hi; Hello Java; Bye
 * Output: Hello Java
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class LongestLineInFile {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Hi\nHello Java\nBye\n");
            String longest = "";
            // Retain the first line with the greatest length.
            for (String line : Files.readAllLines(file)) {
                if (line.length() > longest.length()) longest = line;
            }
            System.out.println(longest);
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
