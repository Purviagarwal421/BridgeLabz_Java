/*
 * Question: Retry a checked operation until it succeeds or attempts are exhausted.
 * Input: First attempt fails, second succeeds
 * Output: Success
 */
package FunctionalInterfaces;

import java.util.*;
import java.util.function.*;
import java.util.concurrent.atomic.AtomicInteger;

public class RetryCheckedOperation {
    @FunctionalInterface
    interface CheckedSupplier<T> { T get() throws Exception; }

    // Preserve the last failure if every attempt fails.
    static <T> T retry(CheckedSupplier<T> operation, int max) throws Exception {
        if (max < 1) throw new IllegalArgumentException("Positive attempt count required");
        for (int i = 1; ; i++) {
            try { return operation.get(); }
            catch (Exception e) { if (i == max) throw e; }
        }
    }
    public static void main(String[] args) throws Exception {
        AtomicInteger attempts = new AtomicInteger();
        CheckedSupplier<String> operation = () -> {
            if (attempts.incrementAndGet() == 1) throw new java.io.IOException("Temporary failure");
            return "Success";
        };
        // Retry the operation at most three times.
        System.out.println(retry(operation, 3));
    }
}
