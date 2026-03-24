public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Booking System\n");

        RoomInventory inventory = new RoomInventory();

        BookingService bookingService = new BookingService();

        // Reservation
        Reservation r1 = new Reservation("Sandhiya", "Single Room");

        // Booking
        String reservationId = bookingService.confirmBooking(r1, inventory);

        // Add-on services
        AddOnServiceManager manager = new AddOnServiceManager();

        manager.addService(reservationId, new AddOnService("Breakfast", 200));
        manager.addService(reservationId, new AddOnService("WiFi", 100));

        manager.displayServices(reservationId);

        double total = manager.calculateTotalCost(reservationId);
        System.out.println("Total Add-On Cost: " + total);

        inventory.displayInventory();
    }
}