package domain;

/**
 * Basic recommendation system.
 */
public class RecommendationEngine {

    public Room recommendRoom(
            Hotel hotel,
            String roomType) {

        Room recommendedRoom = null;

        for (Room room : hotel.getRooms()) {

            if (room.isAvailable()
                    && room.getType().equalsIgnoreCase(roomType)) {

                if (recommendedRoom == null
                        || room.getPricePerNight()
                        < recommendedRoom.getPricePerNight()) {

                    recommendedRoom = room;
                }
            }
        }

        return recommendedRoom;
    }
}