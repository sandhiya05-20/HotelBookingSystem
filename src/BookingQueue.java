import java.util.LinkedList;
import java.util.Queue;

public class BookingQueue {

    private Queue<Reservation> queue;

    public BookingQueue() {
        queue = new LinkedList<>();
    }

    public void addRequest(Reservation reservation) {
        queue.add(reservation);
    }

    public void viewRequests() {
        for (Reservation r : queue) {
            r.display();
        }
    }

    // ✅ ADD THIS METHOD HERE
    public Reservation getNextRequest() {
        return queue.poll(); // removes first request (FIFO)
    }
}