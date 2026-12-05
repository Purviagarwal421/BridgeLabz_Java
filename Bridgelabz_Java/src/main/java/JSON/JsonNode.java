/*
 * Question: Read a field from a JSON tree.
 * Input: {"name":"Asha"}
 * Expected output: Asha
 */
package JSON;

public class JsonNode {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        // Parse JSON into a tree and retrieve a field.
        var tree = mapper.readTree("{\"name\":\"Asha\"}");
        System.out.println(tree.path("name").asText());
    }
}
