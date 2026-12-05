/*
 * Question: Increase product stock by five.
 * Input: {"stock":10}
 * Expected output: {"stock":15}
 */
package JSON;

public class UpdateJsonProductStock {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var product = (com.fasterxml.jackson.databind.node.ObjectNode) mapper.readTree("{\"stock\":10}");
        // Read the old stock and update it.
        product.put("stock", product.path("stock").asInt() + 5);
        System.out.println(product);
    }
}
