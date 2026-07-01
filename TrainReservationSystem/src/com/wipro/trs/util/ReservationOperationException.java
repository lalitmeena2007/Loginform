package com.wipro.trs.util;

public class ReservationOperationException extends Exception {

    public ReservationOperationException() {
        super("Reservation operation failed.");
    }

    public ReservationOperationException(String message) {
        super(message);
    }
    public String toString() {
        return "ReservationOperationException: " + getMessage();
    }
}