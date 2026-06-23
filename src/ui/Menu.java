package ui;

import domain.Guest;
import domain.Hotel;
import domain.Payment;
import domain.RecommendationEngine;
import domain.Reservation;
import domain.Room;

import java.util.ArrayList;

import data.DataManager;
import domain.RecommendationEngine;
import domain.Room;

public class Menu {

    private Hotel hotel;

    public Menu() {

        hotel = new Hotel();
    }

    public void start() {

        int option;

        do {

            Console.writeLine("\n===== HOTEL MANAGEMENT SYSTEM =====");
            Console.writeLine("1. Register Guest");
            Console.writeLine("2. List Guests");
            Console.writeLine("3. Register Room");
            Console.writeLine("4. List Rooms");
            Console.writeLine("5. Create Reservation");
            Console.writeLine("6. List Reservations");
            Console.writeLine("7. Register Payment");
            Console.writeLine("8. List Payments");
            Console.writeLine("9. Save Data");
            Console.writeLine("10. Load Data");
            Console.writeLine("11. Occupancy Report");
            Console.writeLine("12. Recommend Room");
            Console.writeLine("13. Update Guest");
            Console.writeLine("14. Delete Guest");
            Console.writeLine("15. Update Room");
            Console.writeLine("16. Delete Room");
            Console.writeLine("17. Search Guest (ID or Name)");
            Console.writeLine("18. Search Room");
            Console.writeLine("19. Cancel Reservation");
            Console.writeLine("0. Exit");

            option = Integer.parseInt(
                    Console.readLine("Choose an option: "));

            switch (option) {

                case 1:
                    registerGuest();
                    break;

                case 2:
                    hotel.listGuests();
                    break;

                case 3:
                    registerRoom();
                    break;

                case 4:
                    hotel.listRooms();
                    break;

                case 5:
                    createReservation();
                    break;

                case 6:
                    hotel.listReservations();
                    break;
                case 7:
                    registerPayment();
                    break;

                case 8:
                    hotel.listPayments();
                    break;

                case 9:
                    DataManager.saveHotel(hotel);
                    break;

                case 10:
                    hotel = DataManager.loadHotel();
                    break;

                case 11:
                    showOccupancyReport();
                    break;

                case 12:
                    recommendRoom();
                    break;

                case 13:
                    updateGuest();
                    break;

                case 14:
                    deleteGuest();
                    break;

                case 15:
                    updateRoom();
                    break;

                case 16:
                    deleteRoom();
                    break;

                case 17:
                    searchGuest();
                    break;

                case 18:
                    searchRoom();
                    break;

                case 19:
                    cancelReservation();
                    break;
                case 0:
                    Console.writeLine("Goodbye!");
                    break;

                default:
                    Console.writeLine("Invalid option.");
            }

        } while (option != 0);
    }

    private void registerGuest() {

        String id = Console.readLine("Guest ID: ");

        String name = Console.readLine("Full Name: ");

        String phone = Console.readLine("Phone: ");

        String email = Console.readLine("Email: ");

        hotel.registerGuest(
                new domain.Guest(
                        id,
                        name,
                        phone,
                        email));

        Console.writeLine("Guest registered successfully.");
    }

    private void registerRoom() {

        int roomNumber = Integer.parseInt(
                Console.readLine("Room Number: "));

        String type = Console.readLine("Room Type: ");

        double price = Double.parseDouble(
                Console.readLine("Price Per Night: "));

        hotel.registerRoom(
                new domain.Room(
                        roomNumber,
                        type,
                        price));

        Console.writeLine("Room registered successfully.");
    }

    private void createReservation() {

        String reservationId = Console.readLine("Reservation ID: ");

        String guestId = Console.readLine("Guest ID: ");

        int roomNumber = Integer.parseInt(
                Console.readLine("Room Number: "));

        int nights = Integer.parseInt(
                Console.readLine("Number of Nights: "));

        domain.Guest guest = hotel.findGuest(guestId);

        domain.Room room = hotel.findRoom(roomNumber);

        if (guest == null) {

            Console.writeLine("Guest not found.");
            return;
        }

        if (room == null) {

            Console.writeLine("Room not found.");
            return;
        }

        boolean created = hotel.createReservation(
                reservationId,
                guest,
                room,
                nights);

        if (created) {

            Console.writeLine("Reservation created successfully.");

        } else {

            Console.writeLine("Room is already occupied.");
        }
    }

    private void registerPayment() {

        String paymentId = Console.readLine("Payment ID: ");

        String reservationId = Console.readLine("Reservation ID: ");

        Reservation reservation = hotel.findReservation(reservationId);

        if (reservation == null) {

            Console.writeLine("Reservation not found.");
            return;
        }

        double amount = Double.parseDouble(
                Console.readLine("Amount: "));

        Payment payment = new Payment(
                paymentId,
                reservation,
                amount);

        hotel.registerPayment(payment);

        Console.writeLine("Payment registered successfully.");
    }

    private void showOccupancyReport() {

        Console.writeLine("\n===== OCCUPANCY REPORT =====");

        Console.writeLine(
                "Total Rooms: "
                        + hotel.getTotalRooms());

        Console.writeLine(
                "Occupied Rooms: "
                        + hotel.getOccupiedRooms());

        Console.writeLine(
                "Available Rooms: "
                        + hotel.getAvailableRooms());

        Console.writeLine(
                "Occupancy Rate: "
                        + hotel.getOccupancyRate()
                        + "%");
    }

    private void recommendRoom() {

        String roomType = Console.readLine(
                "Enter Room Type: ");

        RecommendationEngine engine = new RecommendationEngine();

        Room room = engine.recommendRoom(
                hotel,
                roomType);

        if (room == null) {

            Console.writeLine(
                    "No available rooms found.");

            return;
        }

        Console.writeLine(
                "\nRecommended Room:");

        Console.writeLine(room);
    }

    private void updateGuest() {

        String id = Console.readLine("Guest ID: ");

        String fullName = Console.readLine("New Name: ");

        String phone = Console.readLine("New Phone: ");

        String email = Console.readLine("New Email: ");

        boolean updated = hotel.updateGuest(
                id,
                fullName,
                phone,
                email);

        if (updated) {

            Console.writeLine(
                    "Guest updated successfully.");

        } else {

            Console.writeLine(
                    "Guest not found.");
        }
    }

    private void deleteGuest() {

        String id = Console.readLine("Guest ID: ");

        boolean deleted = hotel.deleteGuest(id);

        if (deleted) {

            Console.writeLine(
                    "Guest deleted successfully.");

        } else {

            Console.writeLine(
                    "Guest not found.");
        }
    }

    private void updateRoom() {

        int roomNumber = Integer.parseInt(
                Console.readLine("Room Number: "));

        String type = Console.readLine("New Type: ");

        double price = Double.parseDouble(
                Console.readLine("New Price: "));

        boolean updated = hotel.updateRoom(
                roomNumber,
                type,
                price);

        if (updated) {

            Console.writeLine(
                    "Room updated successfully.");

        } else {

            Console.writeLine(
                    "Room not found.");
        }
    }

    private void deleteRoom() {

        int roomNumber = Integer.parseInt(
                Console.readLine("Room Number: "));

        boolean deleted = hotel.deleteRoom(roomNumber);

        if (deleted) {

            Console.writeLine(
                    "Room deleted successfully.");

        } else {

            Console.writeLine(
                    "Room not found.");
        }
    }

    private void searchGuest() {

        String searchValue = Console.readLine(
                "Enter Guest ID or Name: ");

        Guest guest = hotel.findGuest(searchValue);

        if (guest != null) {

            showGuestInformation(guest);

            return;
        }

        ArrayList<Guest> guests = hotel.findGuestsByName(
                searchValue);

        if (guests.isEmpty()) {

            Console.writeLine(
                    "Guest not found.");

            return;
        }

        Console.writeLine(
                "\n===== GUESTS FOUND =====");

        for (Guest currentGuest : guests) {

            showGuestInformation(
                    currentGuest);

            Console.writeLine(
                    "---------------------");
        }
    }

    private void searchRoom() {

        int roomNumber = Integer.parseInt(
                Console.readLine(
                        "Room Number: "));

        Room room = hotel.findRoom(roomNumber);

        if (room == null) {

            Console.writeLine(
                    "Room not found.");
            return;
        }

        Console.writeLine(
                "\n===== ROOM INFORMATION =====");

        Console.writeLine(room);

        if (room.isAvailable()) {

            Console.writeLine(
                    "\nRoom is currently available.");

            return;
        }

        Console.writeLine(
                "\nCurrent Reservation:");

        for (Reservation reservation : hotel.getReservations()) {

            if (reservation.getRoom()
                    .getRoomNumber() == roomNumber) {

                Console.writeLine(
                        "Guest: "
                                + reservation
                                        .getGuest()
                                        .getFullName());

                Console.writeLine(
                        "Reservation ID: "
                                + reservation
                                        .getReservationId());

                Console.writeLine(
                        "Nights: "
                                + reservation
                                        .getNights());

                break;
            }
        }
    }

    private void showGuestInformation(
            Guest guest) {

        Console.writeLine(
                "\n===== GUEST INFORMATION =====");

        Console.writeLine(guest);

        Console.writeLine(
                "\nReservations:");

        boolean hasReservations = false;

        for (Reservation reservation : hotel.getReservations()) {

            if (reservation.getGuest()
                    .getId()
                    .equals(guest.getId())) {

                Console.writeLine(
                        "Reservation ID: "
                                + reservation
                                        .getReservationId());

                Console.writeLine(
                        "Room: "
                                + reservation
                                        .getRoom()
                                        .getRoomNumber());

                Console.writeLine(
                        "Nights: "
                                + reservation
                                        .getNights());

                Console.writeLine(
                        "---------------");

                hasReservations = true;
            }
        }

        if (!hasReservations) {

            Console.writeLine(
                    "No reservations found.");
        }
    }

    private void cancelReservation() {

        String reservationId = Console.readLine(
                "Reservation ID: ");

        boolean cancelled = hotel.cancelReservation(
                reservationId);

        if (cancelled) {

            Console.writeLine(
                    "Reservation cancelled successfully.");

        } else {

            Console.writeLine(
                    "Reservation not found.");
        }
    }
}