package kz.enu.vtrestapi.services;

import kz.enu.vtrestapi.models.Booking;
import kz.enu.vtrestapi.models.Guest;
import kz.enu.vtrestapi.models.Room;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

@Service
public class HotelDataService {

    private final List<Room> rooms = new ArrayList<>();
    private final List<Guest> guests = new ArrayList<>();
    private final List<Booking> bookings = new ArrayList<>();
    private final AtomicInteger guestIdSequence = new AtomicInteger(1);
    private final AtomicInteger bookingIdSequence = new AtomicInteger(1);

    public HotelDataService() {
        rooms.add(new Room(1, "Standard Single", 15000));
        rooms.add(new Room(2, "Comfort Double", 25000));
        rooms.add(new Room(3, "Family Room", 32000));
        rooms.add(new Room(4, "Luxury Suite", 50000));
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public List<Guest> getGuests() {
        return guests;
    }

    public List<Booking> getBookings() {
        return bookings;
    }

    public Guest addGuest(Guest guest) {
        guest.setId(guestIdSequence.getAndIncrement());
        guests.add(guest);
        return guest;
    }

    public Booking addBooking(Booking booking) {
        if (booking.getGuestId() == 0) {
            Guest guest = new Guest();
            guest.setFullname(booking.getGuestName());
            guest.setPhone(booking.getPhone());
            addGuest(guest);
            booking.setGuestId(guest.getId());
        }
        booking.setId(bookingIdSequence.getAndIncrement());
        bookings.add(booking);
        return booking;
    }
}
