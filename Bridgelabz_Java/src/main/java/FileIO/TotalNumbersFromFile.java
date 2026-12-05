/*
 * Question: Read whitespace-separated integers from a file and calculate their sum.
 * Input: 10 20 30
 * Output: 60
 */
package FileIO;

import java.io.IOException;
import java.nio.file.*;
import java.util.*;

public class TotalNumbersFromFile {
    public static void main(String[] args) throws IOException {
        // Create a temporary sample file outside the project.
        Path file = Files.createTempFile("fileio-", ".txt");
        try {
            Files.writeString(file, "10 20\n30\n");
            long sum = 0;
            // Scanner reads integers separated by whitespace.
            try (Scanner scanner = new Scanner(file)) {
                while (scanner.hasNext()) sum += scanner.nextInt();
            }
            System.out.println(sum);
        } finally {
            // Remove the temporary file after use.
            Files.deleteIfExists(file);
        }
    }
}
