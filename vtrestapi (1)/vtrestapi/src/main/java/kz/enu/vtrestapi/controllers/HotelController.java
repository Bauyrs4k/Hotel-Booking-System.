package kz.enu.vtrestapi.controllers;

import kz.enu.vtrestapi.models.Booking;
import kz.enu.vtrestapi.models.Guest;
import kz.enu.vtrestapi.models.Room;
import kz.enu.vtrestapi.services.HotelDataService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class HotelController {

    private final HotelDataService hotelDataService;

    public HotelController(HotelDataService hotelDataService) {
        this.hotelDataService = hotelDataService;
    }

    @GetMapping("/rooms")
    public List<Room> getRooms() {
        return hotelDataService.getRooms();
    }

    @GetMapping("/guests")
    public List<Guest> getGuests() {
        return hotelDataService.getGuests();
    }

    @PostMapping("/guests")
    public Guest addGuest(@RequestBody Guest guest) {
        return hotelDataService.addGuest(guest);
    }

    @PostMapping("/bookings")
    public Booking createBooking(@RequestBody Booking booking) {
        return hotelDataService.addBooking(booking);
    }

    @GetMapping("/bookings")
    public List<Booking> getBookings() {
        return hotelDataService.getBookings();
    }
}
