public class BookingService {

    public String confirmBooking(Reservation request, RoomInventory inventory) {

        String roomType = request.getRoomType();

        if (inventory.getAvailability(roomType) > 0) {

            String roomId = roomType + "-" + System.nanoTime();

            int current = inventory.getAvailability(roomType);
            inventory.updateAvailability(roomType, current - 1);

            System.out.println("CONFIRMED: " + request.getGuestName()
                    + " | " + roomType
                    + " | ID: " + roomId);

            return roomId; // ✅ important

        } else {
            System.out.println("FAILED: " + request.getGuestName());
            return null;
        }
    }
}