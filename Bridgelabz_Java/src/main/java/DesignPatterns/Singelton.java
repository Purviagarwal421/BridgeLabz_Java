/*
 * Question: Ensure that only one configuration instance is created (Singleton pattern).
 * Input: Two getInstance calls
 * Expected output: true
 */
package DesignPatterns;

import java.util.*;

public class Singelton {
    static final class Configuration {
        // JVM class initialization safely creates the single instance.
        private static final Configuration INSTANCE = new Configuration();
        private Configuration() {}
        static Configuration getInstance() { return INSTANCE; }
    }
    public static void main(String[] args) {
        System.out.println(Configuration.getInstance() == Configuration.getInstance());
    }
}
