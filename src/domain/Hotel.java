package domain;

import java.io.Serializable;
import java.util.ArrayList;

/**
 * Main business class.
 */
public class Hotel implements Serializable {

    private ArrayList<Guest> guests;
    private ArrayList<Employee> employees;
    private ArrayList<Room> rooms;
    private ArrayList<Reservation> reservations;
    private ArrayList<Payment> payments;

    public Hotel() {

        guests = new ArrayList<>();
        employees = new ArrayList<>();
        rooms = new ArrayList<>();
        reservations = new ArrayList<>();
        payments = new ArrayList<>();
    }

    public ArrayList<Guest> getGuests() {
        return guests;
    }

    public ArrayList<Room> getRooms() {
        return rooms;
    }

    public ArrayList<Reservation> getReservations() {
        return reservations;
    }

    public ArrayList<Payment> getPayments() {
        return payments;
    }

    public void registerGuest(Guest guest) {

        guests.add(guest);
    }

    public void listGuests() {

        for (Guest guest : guests) {

            System.out.println(guest);
            System.out.println("----------------");
        }
    }

    public Guest findGuest(String id) {

        for (Guest guest : guests) {

            if (guest.getId().equals(id)) {

                return guest;
            }
        }

        return null;
    }

    public boolean deleteGuest(String id) {

        Guest guest = findGuest(id);

        if (guest != null) {

            guests.remove(guest);
            return true;
        }

        return false;
    }

    public void registerRoom(Room room) {

        rooms.add(room);
    }

    public void listRooms() {

        for (Room room : rooms) {

            System.out.println(room);
            System.out.println("----------------");
        }
    }

    public Room findRoom(int roomNumber) {

        for (Room room : rooms) {

            if (room.getRoomNumber() == roomNumber) {

                return room;
            }
        }

        return null;
    }

    public boolean createReservation(
            String reservationId,
            Guest guest,
            Room room,
            int nights) {

        if (!room.isAvailable()) {

            return false;
        }

        Reservation reservation = new Reservation(
                reservationId,
                guest,
                room,
                nights);

        reservations.add(reservation);
        System.out.println("Reservations stored: " + reservations.size());
        room.setAvailable(false);

        return true;
    }

    public Reservation findReservation(String reservationId) {

        for (Reservation reservation : reservations) {

            if (reservation.getReservationId().equals(reservationId)) {

                return reservation;
            }
        }

        return null;
    }

    public void listReservations() {

        if (reservations.isEmpty()) {

            System.out.println("There are no reservations registered.");
            return;
        }

        for (Reservation reservation : reservations) {

            System.out.println(reservation);
            System.out.println("----------------------------");
        }
    }

    public void registerPayment(Payment payment) {

        payments.add(payment);
    }

    public void listPayments() {

        if (payments.isEmpty()) {

            System.out.println("There are no payments registered.");
            return;
        }

        for (Payment payment : payments) {

            System.out.println(payment);
            System.out.println("----------------------------");
        }
    }

    public int getTotalRooms() {

        return rooms.size();
    }

    public int getOccupiedRooms() {

        int occupied = 0;

        for (Room room : rooms) {

            if (!room.isAvailable()) {

                occupied++;
            }
        }

        return occupied;
    }

    public int getAvailableRooms() {

        int available = 0;

        for (Room room : rooms) {

            if (room.isAvailable()) {

                available++;
            }
        }

        return available;
    }

    public double getOccupancyRate() {

        if (rooms.isEmpty()) {

            return 0;
        }

        return (double) getOccupiedRooms() * 100 / rooms.size();
    }

    public boolean updateGuest(
            String id,
            String fullName,
            String phone,
            String email) {

        Guest guest = findGuest(id);

        if (guest == null) {
            return false;
        }

        guest.setFullName(fullName);
        guest.setPhone(phone);
        guest.setEmail(email);

        return true;
    }

    public boolean updateRoom(
            int roomNumber,
            String type,
            double pricePerNight) {

        Room room = findRoom(roomNumber);

        if (room == null) {
            return false;
        }

        room.setType(type);
        room.setPricePerNight(pricePerNight);

        return true;
    }

    public boolean deleteRoom(int roomNumber) {

        Room room = findRoom(roomNumber);

        if (room == null) {
            return false;
        }

        rooms.remove(room);

        return true;
    }

    public ArrayList<Guest> findGuestsByName(
            String searchText) {

        ArrayList<Guest> results = new ArrayList<>();

        for (Guest guest : guests) {

            if (guest.getFullName()
                    .toLowerCase()
                    .contains(
                            searchText.toLowerCase())) {

                results.add(guest);
            }
        }

        return results;
    }

    public boolean cancelReservation(
            String reservationId) {

        Reservation reservation = findReservation(reservationId);

        if (reservation == null) {

            return false;
        }

        reservation.getRoom()
                .setAvailable(true);

        reservations.remove(reservation);

        return true;
    }
}