/*
 * Question: Modify an existing JSON object.
 * Input: {"marks":60}
 * Expected output: {"marks":90}
 */
package JSON;

public class ObjectNode {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var node = (com.fasterxml.jackson.databind.node.ObjectNode) mapper.readTree("{\"marks\":60}");
        // Replace the existing marks field.
        node.put("marks", 90);
        System.out.println(node);
    }
}
