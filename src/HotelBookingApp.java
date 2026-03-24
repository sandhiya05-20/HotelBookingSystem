public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingQueue queue = new BookingQueue();

        // Add requests
        queue.addRequest(new Reservation("Sandhiya", "Single Room"));
        queue.addRequest(new Reservation("Anu", "Double Room"));
        queue.addRequest(new Reservation("Rahul", "Suite Room"));

        // Process
        BookingService service = new BookingService();
        service.processBookings(queue, inventory);

        System.out.println();
        inventory.displayInventory();
    }
}