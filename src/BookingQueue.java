import java.util.LinkedList;
import java.util.Queue;

public class BookingQueue {

    private Queue<Reservation> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }

    // Add request
    public void addRequest(Reservation reservation) {
        queue.add(reservation);
        System.out.println("Booking request added for " + reservation.getGuestName());
    }

    // View all requests (no removal)
    public void viewRequests() {
        System.out.println("\n---- Booking Queue ----");

        for (Reservation r : queue) {
            r.display();
        }
    }
}