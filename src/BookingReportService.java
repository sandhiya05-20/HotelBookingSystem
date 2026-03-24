import java.util.List;

public class BookingReportService {

    public void generateReport(List<Reservation> bookings) {

        System.out.println("\n---- Booking Report ----");

        int total = bookings.size();
        int single = 0, doub = 0, suite = 0;

        for (Reservation r : bookings) {

            if (r.getRoomType().equals("Single Room")) single++;
            else if (r.getRoomType().equals("Double Room")) doub++;
            else if (r.getRoomType().equals("Suite Room")) suite++;
        }

        System.out.println("Total Bookings: " + total);
        System.out.println("Single Rooms: " + single);
        System.out.println("Double Rooms: " + doub);
        System.out.println("Suite Rooms: " + suite);
    }
}
