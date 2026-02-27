package hotel;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class HotelData {

    private static HotelData instance;
    private List<Room> rooms = new ArrayList<>();
    private List<Booking> bookings = new ArrayList<>();

    private HotelData() {
        // Больше комнат
        rooms.add(new Room(101, "Стандарт", 15000));
        rooms.add(new Room(102, "Стандарт", 15000));
        rooms.add(new Room(103, "Стандарт", 15000));
        rooms.add(new Room(201, "Делюкс", 25000));
        rooms.add(new Room(202, "Делюкс", 25000));
        rooms.add(new Room(203, "Делюкс", 25000));
        rooms.add(new Room(301, "Люкс", 45000));
        rooms.add(new Room(302, "Люкс", 45000));
    }

    public static HotelData getInstance() {
        if (instance == null) instance = new HotelData();
        return instance;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public boolean bookRoom(int roomNumber, String guestName) {
        for (Room room : rooms) {
            if (room.getNumber() == roomNumber && !room.isBooked()) {
                room.setBooked(true);
                bookings.add(new Booking(guestName, roomNumber, room.getType(), room.getPrice()));
                return true;
            }
        }
        return false;
    }

    public boolean cancelBooking(int roomNumber) {
        Iterator<Booking> it = bookings.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.getRoomNumber() == roomNumber) {
                it.remove();
                for (Room r : rooms) {
                    if (r.getNumber() == roomNumber) {
                        r.setBooked(false);
                        break;
                    }
                }
                return true;
            }
        }
        return false;
    }
}