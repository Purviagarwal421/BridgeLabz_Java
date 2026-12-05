/*
 * Question: Find lines containing a given whole word, ignoring case.
 * Input: Java is fun; JavaScript; Learn JAVA
 * Output: [Java is fun, Learn JAVA]
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class FindLinesContainingWord {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "Java is fun\nJavaScript\nLearn JAVA\n");
            String word = "java";
            // Match whole words rather than substrings.
            java.util.regex.Pattern pattern = java.util.regex.Pattern.compile(
                    "\\b" + java.util.regex.Pattern.quote(word) + "\\b",
                    java.util.regex.Pattern.CASE_INSENSITIVE);
            List<String> matches = new ArrayList<>();
            for (String line : Files.readAllLines(file)) {
                if (pattern.matcher(line).find()) matches.add(line);
            }
            System.out.println(matches);
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
