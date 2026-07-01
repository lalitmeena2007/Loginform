package com.wipro.trs.util;

public class ReservationNotFoundException extends Exception {

    public ReservationNotFoundException() {
        super("Reservation not found.");
    }

    public ReservationNotFoundException(String message) {
        super(message);
    }
    public String toString() {
        return "ReservationNotFoundException: " + getMessage();
    }
}