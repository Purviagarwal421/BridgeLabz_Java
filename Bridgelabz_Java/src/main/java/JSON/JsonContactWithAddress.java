/*
 * Question: Create a contact with a nested address.
 * Input: Asha, Pune
 * Expected output: {"name":"Asha","address":{"city":"Pune"}}
 */
package JSON;

public class JsonContactWithAddress {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var contact = mapper.createObjectNode();
        // Add a nested address object.
        contact.put("name", "Asha");
        contact.putObject("address").put("city", "Pune");
        System.out.println(contact);
    }
}
