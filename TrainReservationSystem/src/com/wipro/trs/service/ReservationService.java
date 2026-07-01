package com.wipro.trs.service;

import java.util.ArrayList;

import com.wipro.trs.entity.Passenger;
import com.wipro.trs.entity.Reservation;
import com.wipro.trs.entity.Train;
import com.wipro.trs.util.InvalidPassengerException;
import com.wipro.trs.util.ReservationNotFoundException;
import com.wipro.trs.util.ReservationOperationException;
import com.wipro.trs.util.TrainFullException;

public class ReservationService {

    private ArrayList<Passenger> passengers;
    private ArrayList<Train> trains;
    private ArrayList<Reservation> reservations;

    private int reservationCounter = 1;

    public ReservationService(ArrayList<Passenger> passengers,
                              ArrayList<Train> trains,
                              ArrayList<Reservation> reservations) {

        this.passengers = passengers;
        this.trains = trains;
        this.reservations = reservations;
    }

    public boolean validatePassenger(String passengerId)
            throws InvalidPassengerException {

        for (Passenger passenger : passengers) {

            if (passenger.getPassengerId()
                    .equalsIgnoreCase(passengerId)) {

                return true;
            }
        }

        throw new InvalidPassengerException(
                "Passenger ID " + passengerId + " does not exist.");
    }

    public Train findTrain(String trainId)
            throws ReservationOperationException {

        for (Train train : trains) {

            if (train.getTrainId().equalsIgnoreCase(trainId)) {
                return train;
            }
        }

        throw new ReservationOperationException(
                "Train ID " + trainId + " does not exist.");
    }

    public double calculateFare(Train train) {

        return train.getBaseFare();
    }

    public Reservation bookTicket(String passengerId,
                                  String trainId,
                                  String date)
            throws InvalidPassengerException,
                   TrainFullException,
                   ReservationOperationException {

        validatePassenger(passengerId);

        Train selectedTrain = findTrain(trainId);

        if (date == null || date.trim().isEmpty()) {

            throw new ReservationOperationException(
                    "Travel date cannot be empty.");
        }

        if (selectedTrain.getAvailableSeats() <= 0) {

            throw new TrainFullException(
                    "No seats are available in "
                    + selectedTrain.getTrainName());
        }

        double fare = calculateFare(selectedTrain);

        String reservationId =
                String.format("R%03d", reservationCounter);

        reservationCounter++;

        Reservation newReservation = new Reservation(
                reservationId,
                passengerId,
                trainId,
                date,
                fare
        );

        reservations.add(newReservation);

        selectedTrain.setAvailableSeats(
                selectedTrain.getAvailableSeats() - 1
        );

        return newReservation;
    }

    public void cancelReservation(String reservationId)
            throws ReservationNotFoundException {

        Reservation reservationToCancel = null;

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId()
                    .equalsIgnoreCase(reservationId)) {

                reservationToCancel = reservation;
                break;
            }
        }

        if (reservationToCancel == null) {

            throw new ReservationNotFoundException(
                    "Reservation ID "
                    + reservationId
                    + " does not exist.");
        }

        for (Train train : trains) {

            if (train.getTrainId().equalsIgnoreCase(
                    reservationToCancel.getTrainId())) {

                train.setAvailableSeats(
                        train.getAvailableSeats() + 1
                );

                break;
            }
        }

        reservations.remove(reservationToCancel);
    }

    public void printPassengerReservations(String passengerId) {

        boolean reservationFound = false;

        for (Reservation reservation : reservations) {

            if (reservation.getPassengerId()
                    .equalsIgnoreCase(passengerId)) {

                System.out.println(reservation);
                reservationFound = true;
            }
        }

        if (!reservationFound) {

            System.out.println(
                    "No reservations found for passenger: "
                    + passengerId);
        }
    }
}