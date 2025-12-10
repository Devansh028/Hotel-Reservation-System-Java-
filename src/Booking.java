public class Booking {
    private int id;
    private int roomNumber;
    private int guestId;
    private String checkInDate;
    private int nights;
    private double totalAmount;
    private String status;

    public Booking(int id, int roomNumber, int guestId,
            String checkInDate, int nights, double totalAmount, String status) {
        this.id = id;
        this.roomNumber = roomNumber;
        this.guestId = guestId;
        this.checkInDate = checkInDate;
        this.nights = nights;
        this.totalAmount = totalAmount;
        this.status = status;
    }

    public int getId() {
        return id;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public int getGuestId() {
        return guestId;
    }

    public String getCheckInDate() {
        return checkInDate;
    }

    public int getNights() {
        return nights;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return id + "," + roomNumber + "," + guestId + "," +
                checkInDate + "," + nights + "," + totalAmount + "," + status;
    }
}
