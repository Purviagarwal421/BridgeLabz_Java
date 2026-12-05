/*
 * Question: Calculate average marks from student CSV records.
 * Input: Student CSV with columns id,name,department,marks.
 * Rows: 1,Asha,CSE,85; 2,Ravi,ECE,35; 3,Neha,CSE,90
 * Expected output: 70.0
 */
package CSV;

import java.nio.file.*;
import java.util.*;

public class CsvAverageStudentMarks {
    public static void main(String[] args) throws Exception {
        // Create a temporary sample CSV outside the project.
        Path file = Files.createTempFile("students", ".csv");
        try {
            // Write the header and sample student records.
            Files.write(file, List.of("id,name,department,marks", "1,Asha,CSE,85", "2,Ravi,ECE,35", "3,Neha,CSE,90"));
            // Read the simple comma-separated records into memory.
            List<String> lines = Files.readAllLines(file);
            // Process the records according to the question.
            System.out.println(lines.stream().skip(1).mapToInt(s -> Integer.parseInt(s.split(",")[3])).average().orElse(0));
        } finally {
            // Clean up the sample file after processing.
            Files.deleteIfExists(file);
        }
    }
}
