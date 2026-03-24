import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;

public class BookingService {

    private HashMap<String, Set<String>> allocatedRooms;

    public BookingService() {
        allocatedRooms = new HashMap<>();
    }

    public void processBookings(BookingQueue queue, RoomInventory inventory) {

        System.out.println("\n---- Processing Bookings ----");

        Reservation request;

        while ((request = queue.getNextRequest()) != null) {

            String roomType = request.getRoomType();

            if (inventory.getAvailability(roomType) > 0) {

                // Generate unique ID
                String roomId = roomType + "-" + System.nanoTime();

                // Store in Set
                allocatedRooms
                        .computeIfAbsent(roomType, k -> new HashSet<>())
                        .add(roomId);

                // Update inventory
                int current = inventory.getAvailability(roomType);
                inventory.updateAvailability(roomType, current - 1);

                System.out.println("CONFIRMED: " + request.getGuestName()
                        + " | " + roomType
                        + " | ID: " + roomId);

            } else {
                System.out.println("FAILED: " + request.getGuestName()
                        + " | No rooms for " + roomType);
            }
        }
    }
}