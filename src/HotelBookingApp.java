public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Booking System\n");

        // Booking Queue
        BookingQueue bookingQueue = new BookingQueue();

        // Create requests
        Reservation r1 = new Reservation("Sandhiya", "Single Room");
        Reservation r2 = new Reservation("Anu", "Double Room");
        Reservation r3 = new Reservation("Rahul", "Suite Room");

        // Add to queue (FIFO)
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Display queue
        bookingQueue.viewRequests();
    }
}