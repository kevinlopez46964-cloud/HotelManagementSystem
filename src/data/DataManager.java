package data;

import domain.Hotel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Handles data persistence using serialization.
 */
public class DataManager {

    private static final String FILE_NAME = "hotel.dat";

    public static void saveHotel(Hotel hotel) {

        try {

            ObjectOutputStream output =
                    new ObjectOutputStream(
                            new FileOutputStream(FILE_NAME));

            output.writeObject(hotel);

            output.close();

            System.out.println("Data saved successfully.");

        } catch (Exception e) {

            System.out.println("Error saving data.");
            e.printStackTrace();
        }
    }

    public static Hotel loadHotel() {

        try {

            ObjectInputStream input =
                    new ObjectInputStream(
                            new FileInputStream(FILE_NAME));

            Hotel hotel =
                    (Hotel) input.readObject();

            input.close();

            System.out.println("Data loaded successfully.");

            return hotel;

        } catch (Exception e) {

            System.out.println("No saved data found.");

            return new Hotel();
        }
    }
}