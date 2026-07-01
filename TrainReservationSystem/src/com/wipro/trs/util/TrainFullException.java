package com.wipro.trs.util;

public class TrainFullException extends Exception {

    public TrainFullException() {
        super("Train is full. No seats are available.");
    }

    public TrainFullException(String message) {
        super(message);
    }
    public String toString() {
        return "TrainFullException: " + getMessage();
    }
}