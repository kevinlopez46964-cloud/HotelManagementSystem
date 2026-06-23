package domain;

import java.io.Serializable;

/**
 * Represents a hotel room.
 */
public class Room implements Serializable {

    private int roomNumber;
    private String type;
    private double pricePerNight;
    private boolean available;

    public Room(
            int roomNumber,
            String type,
            double pricePerNight) {

        this.roomNumber = roomNumber;
        this.type = type;
        this.pricePerNight = pricePerNight;
        this.available = true;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public double getPricePerNight() {
        return pricePerNight;
    }

    public void setPricePerNight(double pricePerNight) {
        this.pricePerNight = pricePerNight;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    

    @Override
    public String toString() {
        return "Room: " + roomNumber +
                " | Type: " + type +
                " | Price: $" + pricePerNight +
                " | Available: " + available;
    }
}