/*
 * Question: Create notification objects through a factory method.
 * Input: email
 * Expected output: Email sent
 */
package DesignPatterns;

import java.util.*;

public class Factory {
    interface Notification { void send(); }
    static class Email implements Notification { public void send() { System.out.println("Email sent"); } }
    static class Sms implements Notification { public void send() { System.out.println("SMS sent"); } }
    // Subclasses decide which notification object to construct.
    abstract static class Creator {
        abstract Notification create();
        void notifyUser() { create().send(); }
    }
    static class EmailCreator extends Creator { Notification create() { return new Email(); } }
    static class SmsCreator extends Creator { Notification create() { return new Sms(); } }
    public static void main(String[] args) { new EmailCreator().notifyUser(); }
}
