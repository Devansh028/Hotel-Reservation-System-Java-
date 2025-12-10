import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        HotelService service = new HotelService();
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== Hotel Reservation System ===");
            System.out.println("1. Add Room");
            System.out.println("2. View Rooms");
            System.out.println("3. Add Guest");
            System.out.println("4. View Guests");
            System.out.println("5. Book Room");
            System.out.println("6. View Bookings");
            System.out.println("7. Check-in");
            System.out.println("8. Check-out");
            System.out.println("9. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch (choice) {
                case 1:
                    System.out.print("Enter Room Number: ");
                    int roomNo = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Room Type (Single/Double/Suite): ");
                    String type = sc.nextLine();
                    System.out.print("Enter Price Per Night: ");
                    double price = sc.nextDouble();
                    sc.nextLine();
                    service.addRoom(new Room(roomNo, type, price, true));
                    break;

                case 2:
                    service.viewRooms();
                    break;

                case 3:
                    int guestId = service.generateGuestId();
                    System.out.print("Enter Guest Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Phone: ");
                    String phone = sc.nextLine();
                    service.addGuest(new Guest(guestId, name, phone));
                    System.out.println("Generated Guest ID: " + guestId);
                    break;

                case 4:
                    service.viewGuests();
                    break;

                case 5:
                    System.out.print("Enter Room Number: ");
                    int bRoom = sc.nextInt();
                    System.out.print("Enter Guest ID: ");
                    int bGuest = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Check-in Date (e.g. 2025-12-09): ");
                    String date = sc.nextLine();
                    System.out.print("Enter Number of Nights: ");
                    int nights = sc.nextInt();
                    service.bookRoom(bRoom, bGuest, date, nights);
                    break;

                case 6:
                    service.viewBookings();
                    break;

                case 7:
                    System.out.print("Enter Booking ID to Check-in: ");
                    int inId = sc.nextInt();
                    service.checkIn(inId);
                    break;

                case 8:
                    System.out.print("Enter Booking ID to Check-out: ");
                    int outId = sc.nextInt();
                    service.checkOut(outId);
                    break;

                case 9:
                    System.out.println("Exiting...");
                    return;

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
