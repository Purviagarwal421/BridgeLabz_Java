/*
 * Question: Serialize and deserialize a Java object.
 * Input: Asha
 * Expected output: Asha
 */
package JSON;

public class ObjectMapper {
    public record Student(String name) {}
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        // Convert a Java record to JSON and back.
        String json = mapper.writeValueAsString(new Student("Asha"));
        Student restored = mapper.readValue(json, Student.class);
        System.out.println(restored.name());
    }
}
