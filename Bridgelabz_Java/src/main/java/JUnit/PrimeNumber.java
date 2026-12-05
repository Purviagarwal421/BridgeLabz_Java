/*
 * Question: Check whether an integer is prime.
 * Input: 7, 9
 * Expected output: true, false
 */
package JUnit;

public class PrimeNumber {
    public boolean isPrime(int n) {
        // Numbers below two are not prime.
        if (n < 2) return false;
        // Check factors up to the square root without overflow.
        for (int i=2; i<=n/i; i++) if (n%i==0) return false;
        return true;
    }
}
