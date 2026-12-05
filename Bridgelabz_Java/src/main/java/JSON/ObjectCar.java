/*
 * Question: Serialize a Java car record to JSON.
 * Input: Tata, 2025
 * Expected output: {"brand":"Tata","year":2025}
 */
package JSON;

public class ObjectCar {
    public record Car(String brand, int year) {}
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        // Serialize a Java record using Jackson.
        System.out.println(mapper.writeValueAsString(new Car("Tata", 2025)));
    }
}
