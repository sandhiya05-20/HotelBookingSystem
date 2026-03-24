public class HotelBookingApp {

    public static void main(String[] args) {

        RoomInventory inventory = new RoomInventory();
        BookingService bookingService = new BookingService();
        BookingHistory history = new BookingHistory();

        // Reservations
        Reservation r1 = new Reservation("Sandhiya", "Single Room");
        Reservation r2 = new Reservation("Anu", "Double Room");

        // Booking
        bookingService.confirmBooking(r1, inventory, history);
        bookingService.confirmBooking(r2, inventory, history);

        // Show history
        history.displayHistory();

        // Report
        BookingReportService report = new BookingReportService();
        report.generateReport(history.getAllBookings());
    }
}