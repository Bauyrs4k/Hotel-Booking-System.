package kz.enu.vtrestapi.models;

public class Booking {

    private int id;
    private int guestId;
    private int roomId;
    private String guestName;
    private String phone;
    private String checkInDate;
    private String checkInTime;

    public Booking() {}

    public Booking(int id, int guestId, int roomId, String guestName, String phone, String checkInDate, String checkInTime) {
        this.id = id;
        this.guestId = guestId;
        this.roomId = roomId;
        this.guestName = guestName;
        this.phone = phone;
        this.checkInDate = checkInDate;
        this.checkInTime = checkInTime;
    }

    public int getId() { return id; }
    public int getGuestId() { return guestId; }
    public int getRoomId() { return roomId; }
    public String getGuestName() { return guestName; }
    public String getPhone() { return phone; }
    public String getCheckInDate() { return checkInDate; }
    public String getCheckInTime() { return checkInTime; }

    public void setId(int id) { this.id = id; }
    public void setGuestId(int guestId) { this.guestId = guestId; }
    public void setRoomId(int roomId) { this.roomId = roomId; }
    public void setGuestName(String guestName) { this.guestName = guestName; }
    public void setPhone(String phone) { this.phone = phone; }
    public void setCheckInDate(String checkInDate) { this.checkInDate = checkInDate; }
    public void setCheckInTime(String checkInTime) { this.checkInTime = checkInTime; }
}
