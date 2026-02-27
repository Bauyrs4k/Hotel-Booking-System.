package hotel;

public class Booking {
    private String guestName;
    private int roomNumber;
    private String roomType;
    private double price;

    public Booking(String guestName, int roomNumber, String roomType, double price) {
        this.guestName = guestName;
        this.roomNumber = roomNumber;
        this.roomType = roomType;
        this.price = price;
    }

    public String getGuestName() {
        return guestName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomType() {
        return roomType;
    }

    public double getPrice() {
        return price;
    }
}