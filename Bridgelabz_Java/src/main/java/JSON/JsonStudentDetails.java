/*
 * Question: Create JSON for a student.
 * Input: id=1, name=Asha
 * Expected output: {"id":1,"name":"Asha"}
 */
package JSON;

public class JsonStudentDetails {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        // Populate the student object.
        var student = mapper.createObjectNode();
        student.put("id", 1).put("name", "Asha");
        System.out.println(student);
    }
}
