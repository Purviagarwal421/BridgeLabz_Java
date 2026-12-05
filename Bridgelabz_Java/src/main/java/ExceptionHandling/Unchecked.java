/*
 * Question: Demonstrate catching an unchecked runtime exception.
 * Input: Access index 5 in an array of length 2
 * Output: Invalid array index
 */
package ExceptionHandling;

public class Unchecked {
    public static void main(String[] args) {
        int[] values = {10, 20};
        try {
            // Runtime exceptions do not require a throws declaration.
            System.out.println(values[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index");
        }
    }
}
