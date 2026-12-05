/*
 * Question: Write passing student records into a separate CSV file.
 * Input: Student CSV with columns id,name,department,marks.
 * Rows: 1,Asha,CSE,85; 2,Ravi,ECE,35; 3,Neha,CSE,90
 * Expected output: [id,name,department,marks, 1,Asha,CSE,85, 3,Neha,CSE,90]
 */
package CSV;

import java.nio.file.*;
import java.util.*;

public class CsvPassReportFile {
    public static void main(String[] args) throws Exception {
        // Create a temporary sample CSV outside the project.
        Path file = Files.createTempFile("students", ".csv");
        try {
            // Write the header and sample student records.
            Files.write(file, List.of("id,name,department,marks", "1,Asha,CSE,85", "2,Ravi,ECE,35", "3,Neha,CSE,90"));
            // Read the simple comma-separated records into memory.
            List<String> lines = Files.readAllLines(file);
            // Process the records according to the question.
            List<String> report = new ArrayList<>();
            report.add(lines.get(0));
            lines.stream().skip(1).filter(s -> Integer.parseInt(s.split(",")[3]) >= 40).forEach(report::add);
            Path output = Files.createTempFile("pass-report", ".csv");
            try { Files.write(output, report); System.out.println(Files.readAllLines(output)); }
            finally { Files.deleteIfExists(output); }
        } finally {
            // Clean up the sample file after processing.
            Files.deleteIfExists(file);
        }
    }
}
