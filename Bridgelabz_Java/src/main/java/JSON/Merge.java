/*
 * Question: Merge two JSON objects; second object wins on conflicts.
 * Input: {"a":1}, {"b":2}
 * Expected output: {"a":1,"b":2}
 */
package JSON;

public class Merge {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var first = (com.fasterxml.jackson.databind.node.ObjectNode) mapper.readTree("{\"a\":1}");
        var second = (com.fasterxml.jackson.databind.node.ObjectNode) mapper.readTree("{\"b\":2}");
        // Copy all fields from the second object.
        first.setAll(second);
        System.out.println(first);
    }
}
