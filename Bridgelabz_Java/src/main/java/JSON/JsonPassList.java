/*
 * Question: Filter students with marks at least 40.
 * Input: Asha:80, Ravi:30
 * Expected output: ["Asha"]
 */
package JSON;

public class JsonPassList {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var students = mapper.readTree("[{\"name\":\"Asha\",\"marks\":80},{\"name\":\"Ravi\",\"marks\":30}]");
        var passed = mapper.createArrayNode();
        // Keep only passing students.
        for (var student : students) if (student.path("marks").asInt() >= 40) passed.add(student.path("name").asText());
        System.out.println(passed);
    }
}
