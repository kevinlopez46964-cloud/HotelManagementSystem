package domain;

import java.io.Serializable;

/**
 * Represents a hotel reservation.
 */
public class Reservation implements Serializable {

    private String reservationId;
    private Guest guest;
    private Room room;
    private int nights;

    public Reservation(
            String reservationId,
            Guest guest,
            Room room,
            int nights) {

        this.reservationId = reservationId;
        this.guest = guest;
        this.room = room;
        this.nights = nights;
    }

    public String getReservationId() {
        return reservationId;
    }

    public Guest getGuest() {
        return guest;
    }

    public Room getRoom() {
        return room;
    }

    public int getNights() {
        return nights;
    }

    public double calculateTotal() {
        return room.getPricePerNight() * nights;
    }

    @Override
    public String toString() {
        return "Reservation ID: " + reservationId +
                "\nGuest: " + guest.getFullName() +
                "\nRoom: " + room.getRoomNumber() +
                "\nNights: " + nights +
                "\nTotal: $" + calculateTotal();
    }
}