public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Booking Management System\n");

        RoomInventory inventory = new RoomInventory();

        // Search service
        RoomSearchService searchService = new RoomSearchService();

        // Perform search
        searchService.searchAvailableRooms(inventory);
    }
}