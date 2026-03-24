public class HotelBookingApp {

    public static void main(String[] args) {

        System.out.println("Welcome to Hotel Booking Management System\n");

        // Room objects
        Room r1 = new SingleRoom();
        Room r2 = new DoubleRoom();
        Room r3 = new SuiteRoom();

        // Inventory
        RoomInventory inventory = new RoomInventory();

        // Display room details
        System.out.println("---- Room Details ----");
        r1.displayDetails();
        System.out.println();

        r2.displayDetails();
        System.out.println();

        r3.displayDetails();
        System.out.println();

        // Display centralized inventory
        inventory.displayInventory();
    }
}