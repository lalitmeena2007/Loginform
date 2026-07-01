package com.wipro.trs.util;

public class InvalidPassengerException extends Exception {

    public InvalidPassengerException() {
        super("Invalid passenger ID.");
    }

    public InvalidPassengerException(String message) {
        super(message);
    }
    public String toString() {
        return "InvalidPassengerException: " + getMessage();
    }
}