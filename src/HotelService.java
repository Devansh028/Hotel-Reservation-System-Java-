import java.io.*;
import java.util.*;

public class HotelService {
    private List<Room> rooms;
    private List<Guest> guests;
    private List<Booking> bookings;
    private static final String ROOMS_FILE = "rooms.txt";
    private static final String GUESTS_FILE = "guests.txt";
    private static final String BOOKINGS_FILE = "bookings.txt";

    public HotelService() {
        rooms = loadRooms();
        guests = loadGuests();
        bookings = loadBookings();
    }

    private List<Room> loadRooms() {
        List<Room> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(ROOMS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                int roomNo = Integer.parseInt(d[0]);
                String type = d[1];
                double price = Double.parseDouble(d[2]);
                boolean available = Boolean.parseBoolean(d[3]);
                list.add(new Room(roomNo, type, price, available));
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading rooms: " + e.getMessage());
        }
        return list;
    }

    private List<Guest> loadGuests() {
        List<Guest> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(GUESTS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                int id = Integer.parseInt(d[0]);
                String name = d[1];
                String phone = d[2];
                list.add(new Guest(id, name, phone));
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading guests: " + e.getMessage());
        }
        return list;
    }

    private List<Booking> loadBookings() {
        List<Booking> list = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(BOOKINGS_FILE))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] d = line.split(",");
                int id = Integer.parseInt(d[0]);
                int roomNo = Integer.parseInt(d[1]);
                int guestId = Integer.parseInt(d[2]);
                String date = d[3];
                int nights = Integer.parseInt(d[4]);
                double total = Double.parseDouble(d[5]);
                String status = d[6];
                list.add(new Booking(id, roomNo, guestId, date, nights, total, status));
            }
        } catch (FileNotFoundException e) {
        } catch (Exception e) {
            System.out.println("Error loading bookings: " + e.getMessage());
        }
        return list;
    }

    private void saveRooms() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(ROOMS_FILE))) {
            for (Room r : rooms) {
                bw.write(r.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving rooms: " + e.getMessage());
        }
    }

    private void saveGuests() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(GUESTS_FILE))) {
            for (Guest g : guests) {
                bw.write(g.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving guests: " + e.getMessage());
        }
    }

    private void saveBookings() {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(BOOKINGS_FILE))) {
            for (Booking b : bookings) {
                bw.write(b.toString());
                bw.newLine();
            }
        } catch (Exception e) {
            System.out.println("Error saving bookings: " + e.getMessage());
        }
    }

    public int generateGuestId() {
        if (guests.isEmpty())
            return 1001;
        return guests.get(guests.size() - 1).getId() + 1;
    }

    public int generateBookingId() {
        if (bookings.isEmpty())
            return 5001;
        return bookings.get(bookings.size() - 1).getId() + 1;
    }

    public void addRoom(Room r) {
        for (Room room : rooms) {
            if (room.getRoomNumber() == r.getRoomNumber()) {
                System.out.println("Room number already exists!");
                return;
            }
        }
        rooms.add(r);
        saveRooms();
        System.out.println("Room added successfully!");
    }

    public void viewRooms() {
        if (rooms.isEmpty()) {
            System.out.println("No rooms found.");
            return;
        }
        for (Room r : rooms) {
            System.out.println(r);
        }
    }

    public Room findRoom(int roomNo) {
        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo) {
                return r;
            }
        }
        return null;
    }

    public void addGuest(Guest g) {
        guests.add(g);
        saveGuests();
        System.out.println("Guest added successfully!");
    }

    public void viewGuests() {
        if (guests.isEmpty()) {
            System.out.println("No guests found.");
            return;
        }
        for (Guest g : guests) {
            System.out.println(g);
        }
    }

    public Guest findGuest(int guestId) {
        for (Guest g : guests) {
            if (g.getId() == guestId) {
                return g;
            }
        }
        return null;
    }

    public void bookRoom(int roomNo, int guestId, String date, int nights) {
        Room r = findRoom(roomNo);
        if (r == null) {
            System.out.println("Room not found!");
            return;
        }
        if (!r.isAvailable()) {
            System.out.println("Room is not available!");
            return;
        }
        Guest g = findGuest(guestId);
        if (g == null) {
            System.out.println("Guest not found!");
            return;
        }
        double total = r.getPricePerNight() * nights;
        int bookingId = generateBookingId();
        Booking b = new Booking(bookingId, roomNo, guestId, date, nights, total, "BOOKED");
        bookings.add(b);
        r.setAvailable(false);
        saveRooms();
        saveBookings();
        System.out.println("Booking successful! Booking ID: " + bookingId);
        System.out.println("Total amount: " + total);
    }

    public void viewBookings() {
        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }
        for (Booking b : bookings) {
            System.out.println(b);
        }
    }

    public Booking findBooking(int bookingId) {
        for (Booking b : bookings) {
            if (b.getId() == bookingId) {
                return b;
            }
        }
        return null;
    }

    public void checkIn(int bookingId) {
        Booking b = findBooking(bookingId);
        if (b == null) {
            System.out.println("Booking not found!");
            return;
        }
        if (!b.getStatus().equals("BOOKED")) {
            System.out.println("Only BOOKED bookings can be checked-in!");
            return;
        }
        b.setStatus("CHECKED_IN");
        saveBookings();
        System.out.println("Check-in successful!");
    }

    public void checkOut(int bookingId) {
        Booking b = findBooking(bookingId);
        if (b == null) {
            System.out.println("Booking not found!");
            return;
        }
        if (!b.getStatus().equals("CHECKED_IN")) {
            System.out.println("Only CHECKED_IN bookings can be checked-out!");
            return;
        }
        b.setStatus("CHECKED_OUT");
        Room r = findRoom(b.getRoomNumber());
        if (r != null) {
            r.setAvailable(true);
            saveRooms();
        }
        saveBookings();
        System.out.println("Check-out successful! Room is now available.");
    }
}
