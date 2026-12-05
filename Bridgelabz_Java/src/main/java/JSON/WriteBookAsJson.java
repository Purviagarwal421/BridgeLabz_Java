/*
 * Question: Write a book to a JSON file and read it back.
 * Input: Java, 2026
 * Expected output: {"title":"Java","year":2026}
 */
package JSON;

public class WriteBookAsJson {
    
    public static void main(String[] args) throws Exception {
        // Initialize Jackson for JSON processing.
        var mapper = new com.fasterxml.jackson.databind.ObjectMapper();
        var book = mapper.createObjectNode().put("title", "Java").put("year", 2026);
        // Use a temporary file so the project remains clean.
        var file = java.nio.file.Files.createTempFile("book-", ".json");
        try {
            mapper.writeValue(file.toFile(), book);
            System.out.println(mapper.readTree(file.toFile()));
        } finally { java.nio.file.Files.deleteIfExists(file); }
    }
}
