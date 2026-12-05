/*
 * Question: Check whether a string is valid JSON.
 * Input: {"id":1}
 * Expected output: true
 */
package JSON;

public class Validate {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        // Reject malformed JSON and trailing tokens.
        mapper.enable(com.fasterxml.jackson.databind.DeserializationFeature.FAIL_ON_TRAILING_TOKENS);
        String input = "{\"id\":1}";
        try { System.out.println(!mapper.readTree(input).isMissingNode()); }
        catch (com.fasterxml.jackson.core.JsonProcessingException ex) { System.out.println(false); }
    }
}
