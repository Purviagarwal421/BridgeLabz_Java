/*
 * Question: Find the largest of three integers.
 * Input: 2, 9, 4
 * Expected output: 9
 */
package JUnit;

public class MaximumNumber {
    // Compare the three values.
    public int max(int a,int b,int c) { return Math.max(a, Math.max(b,c)); }
}
