package domain;

import java.io.Serializable;

/**
 * Represents a payment.
 */
public class Payment implements Serializable {

    private String paymentId;
    private Reservation reservation;
    private double amount;

    public Payment(
            String paymentId,
            Reservation reservation,
            double amount) {

        this.paymentId = paymentId;
        this.reservation = reservation;
        this.amount = amount;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public Reservation getReservation() {
        return reservation;
    }

    public double getAmount() {
        return amount;
    }

    @Override
    public String toString() {

        return "Payment ID: " + paymentId +
                "\nReservation: " + reservation.getReservationId() +
                "\nAmount: $" + amount;
    }
}