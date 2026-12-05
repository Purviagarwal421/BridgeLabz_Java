/*
 * Question: Demonstrate handling a checked IOException.
 * Input: An input operation fails
 * Output: Input operation failed
 */
package ExceptionHandling;

import java.io.*;

public class Checked {
    // A checked exception must be caught or declared.
    static void readData() throws IOException {
        throw new IOException("Input operation failed");
    }
    public static void main(String[] args) {
        try { readData(); }
        catch (IOException e) { System.out.println(e.getMessage()); }
    }
}
