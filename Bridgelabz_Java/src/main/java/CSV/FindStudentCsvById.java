/*
 * Question: Find the student record with ID 2.
 * Input: Student CSV with columns id,name,department,marks.
 * Rows: 1,Asha,CSE,85; 2,Ravi,ECE,35; 3,Neha,CSE,90
 * Expected output: 2,Ravi,ECE,35
 */
package CSV;

import java.nio.file.*;
import java.util.*;

public class FindStudentCsvById {
    public static void main(String[] args) throws Exception {
        // Create a temporary sample CSV outside the project.
        Path file = Files.createTempFile("students", ".csv");
        try {
            // Write the header and sample student records.
            Files.write(file, List.of("id,name,department,marks", "1,Asha,CSE,85", "2,Ravi,ECE,35", "3,Neha,CSE,90"));
            // Read the simple comma-separated records into memory.
            List<String> lines = Files.readAllLines(file);
            // Process the records according to the question.
            lines.stream().skip(1).filter(s -> s.split(",")[0].equals("2")).findFirst().ifPresentOrElse(System.out::println, () -> System.out.println("Not found"));
        } finally {
            // Clean up the sample file after processing.
            Files.deleteIfExists(file);
        }
    }
}
