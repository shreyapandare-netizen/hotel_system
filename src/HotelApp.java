import java.sql.Date;
import java.util.List;
import java.util.Scanner;

public class HotelApp {
    private static final RoomManager        roomManager        = new RoomManager();
    private static final ReservationManager reservationManager = new ReservationManager();
    private static final Scanner            sc                 = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("   WELCOME TO HOTEL MANAGEMENT SYSTEM   ");
        System.out.println("=========================================");
        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("Enter choice: ");
            System.out.println();
            switch (choice) {
                case 1 -> viewAllRooms();
                case 2 -> viewAvailableRooms();
                case 3 -> checkInGuest();
                case 4 -> checkOutGuest();
                case 5 -> viewActiveReservations();
                case 6 -> viewAllReservations();
                case 0 -> { running = false; DBConnection.closeConnection(); }
                default -> System.out.println("  Invalid option. Please try again.");
            }
        }
        System.out.println("\n  Thank you for using Hotel Management System. Goodbye!");
    }

    private static void printMainMenu() {
        System.out.println("\n-----------------------------------------");
        System.out.println("              MAIN MENU                  ");
        System.out.println("-----------------------------------------");
        System.out.println("  [1] View All Rooms");
        System.out.println("  [2] View Available Rooms");
        System.out.println("  [3] Check-In Guest");
        System.out.println("  [4] Check-Out Guest");
        System.out.println("  [5] View Active Reservations");
        System.out.println("  [6] View All Reservations (History)");
        System.out.println("  [0] Exit");
        System.out.println("-----------------------------------------");
    }

    private static void viewAllRooms() {
        System.out.println("\n--- ALL ROOMS ---");
        roomManager.printRoomsTable(roomManager.getAllRooms());
    }

    private static void viewAvailableRooms() {
        System.out.println("\n--- AVAILABLE ROOMS ---");
        roomManager.printRoomsTable(roomManager.getAvailableRooms());
    }

    private static void checkInGuest() {
        System.out.println("\n--- CHECK-IN GUEST ---");
        List<Room> available = roomManager.getAvailableRooms();
        System.out.println("  Available Rooms:");
        roomManager.printRoomsTable(available);
        if (available.isEmpty()) return;

        System.out.println("\n  Enter Guest Details:");
        System.out.print("  Full Name    : "); String name    = sc.nextLine().trim();
        System.out.print("  Email        : "); String email   = sc.nextLine().trim();
        System.out.print("  Phone        : "); String phone   = sc.nextLine().trim();
        System.out.print("  ID Proof No. : "); String idProof = sc.nextLine().trim();

        int roomId = readInt("  Room ID to book: ");
        System.out.print("  Check-In Date (YYYY-MM-DD) [Enter for today]: ");
        String dateStr = sc.nextLine().trim();
        Date checkIn = dateStr.isEmpty() ? new Date(System.currentTimeMillis()) : Date.valueOf(dateStr);

        int guestId = reservationManager.addGuest(name, email, phone, idProof);
        if (guestId == -1) { System.out.println("  Failed to add guest."); return; }
        if (reservationManager.checkIn(guestId, roomId, checkIn))
            System.out.printf("%n  Check-in successful! Guest '%s' assigned to Room ID %d.%n", name, roomId);
        else
            System.out.println("  Check-in failed.");
    }

    private static void checkOutGuest() {
        System.out.println("\n--- CHECK-OUT GUEST ---");
        System.out.println("  Active Reservations:");
        reservationManager.printReservationsTable(reservationManager.getActiveReservations());

        int resId = readInt("  Reservation ID to check out: ");
        System.out.print("  Check-Out Date (YYYY-MM-DD) [Enter for today]: ");
        String dateStr = sc.nextLine().trim();
        Date checkOut = dateStr.isEmpty() ? new Date(System.currentTimeMillis()) : Date.valueOf(dateStr);

        if (reservationManager.checkOut(resId, checkOut))
            System.out.println("\n  Check-out successful! Room is now available.");
        else
            System.out.println("  Check-out failed.");
    }

    private static void viewActiveReservations() {
        System.out.println("\n--- ACTIVE RESERVATIONS ---");
        reservationManager.printReservationsTable(reservationManager.getActiveReservations());
    }

    private static void viewAllReservations() {
        System.out.println("\n--- ALL RESERVATIONS (HISTORY) ---");
        reservationManager.printReservationsTable(reservationManager.getAllReservations());
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            try { return Integer.parseInt(sc.nextLine().trim()); }
            catch (NumberFormatException e) { System.out.println("  Please enter a valid number."); }
        }
    }
}
