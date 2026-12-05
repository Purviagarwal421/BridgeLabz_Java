/*
 * Question: Count orders by status.
 * Input: [{"status":"paid"},{"status":"paid"}]
 * Expected output: {paid=2}
 */
package JSON;

public class CountJsonOrdersByStatus {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var orders = mapper.readTree("[{\"status\":\"paid\"},{\"status\":\"paid\"}]");
        // Count each status in insertion order.
        var counts = new java.util.LinkedHashMap<String,Integer>();
        for (var order : orders) counts.merge(order.path("status").asText(), 1, Integer::sum);
        System.out.println(counts);
    }
}
