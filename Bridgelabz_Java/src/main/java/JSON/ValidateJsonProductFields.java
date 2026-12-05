/*
 * Question: Validate product name and nonnegative numeric price.
 * Input: {"name":"Pen","price":20}
 * Expected output: true
 */
package JSON;

public class ValidateJsonProductFields {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var product = mapper.readTree("{\"name\":\"Pen\",\"price\":20}");
        // Check required fields and their types.
        boolean valid = product.path("name").isTextual() && !product.path("name").asText().isBlank()
                && product.path("price").isNumber() && product.path("price").asDouble() >= 0;
        System.out.println(valid);
    }
}
