import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class BookingService {

    private HashMap<String, Set<String>> allocatedRooms;

    public BookingService() {
        allocatedRooms = new HashMap<>();
    }

    // ✅ UPDATED METHOD WITH BOOKING HISTORY
    public String confirmBooking(Reservation request, RoomInventory inventory, BookingHistory history) {

        String roomType = request.getRoomType();

        // Check availability
        if (inventory.getAvailability(roomType) > 0) {

            // Generate unique room ID
            String roomId = roomType + "-" + System.nanoTime();

            // Store allocated room (prevents duplicates)
            allocatedRooms
                    .computeIfAbsent(roomType, k -> new HashSet<>())
                    .add(roomId);

            // Update inventory
            int current = inventory.getAvailability(roomType);
            inventory.updateAvailability(roomType, current - 1);

            // ✅ ADD TO BOOKING HISTORY
            history.addBooking(request);

            // Confirm booking
            System.out.println("CONFIRMED: " + request.getGuestName()
                    + " | " + roomType
                    + " | ID: " + roomId);

            return roomId;

        } else {
            System.out.println("FAILED: " + request.getGuestName()
                    + " | No rooms available for " + roomType);

            return null;
        }
    }
}