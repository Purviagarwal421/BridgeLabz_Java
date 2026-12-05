/*
 * Question: Count passing and failing students using 40 as the pass mark.
 * Input: Student CSV with columns id,name,department,marks.
 * Rows: 1,Asha,CSE,85; 2,Ravi,ECE,35; 3,Neha,CSE,90
 * Expected output: Pass: 2, Fail: 1
 */
package CSV;

import java.nio.file.*;
import java.util.*;

public class CsvPassFailCounts {
    public static void main(String[] args) throws Exception {
        // Create a temporary sample CSV outside the project.
        Path file = Files.createTempFile("students", ".csv");
        try {
            // Write the header and sample student records.
            Files.write(file, List.of("id,name,department,marks", "1,Asha,CSE,85", "2,Ravi,ECE,35", "3,Neha,CSE,90"));
            // Read the simple comma-separated records into memory.
            List<String> lines = Files.readAllLines(file);
            // Process the records according to the question.
            long pass = lines.stream().skip(1).filter(s -> Integer.parseInt(s.split(",")[3]) >= 40).count();
            System.out.println("Pass: " + pass + ", Fail: " + (lines.size() - 1 - pass));
        } finally {
            // Clean up the sample file after processing.
            Files.deleteIfExists(file);
        }
    }
}
