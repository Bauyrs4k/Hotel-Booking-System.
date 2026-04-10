package kz.enu.vtrestapi.controllers;

import kz.enu.vtrestapi.models.Booking;
import kz.enu.vtrestapi.services.HotelDataService;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    private final HotelDataService hotelDataService;

    public HomeController(HotelDataService hotelDataService) {
        this.hotelDataService = hotelDataService;
    }

    @GetMapping("/home")
    public String home(Model model, Authentication auth) {
        model.addAttribute("username", auth.getName());
        model.addAttribute("rooms", hotelDataService.getRooms());
        return "home";
    }

    @PostMapping("/booking")
    public String booking(@RequestParam String guestName,
                          @RequestParam String phone,
                          @RequestParam int roomId,
                          @RequestParam String checkInDate,
                          @RequestParam String checkInTime,
                          Model model,
                          Authentication auth) {
        Booking booking = new Booking();
        booking.setGuestName(guestName);
        booking.setPhone(phone);
        booking.setRoomId(roomId);
        booking.setCheckInDate(checkInDate);
        booking.setCheckInTime(checkInTime);
        hotelDataService.addBooking(booking);

        model.addAttribute("username", auth.getName());
        model.addAttribute("rooms", hotelDataService.getRooms());
        model.addAttribute("bookingSuccess", true);
        model.addAttribute("bookingGuestName", guestName);
        model.addAttribute("bookingDateTime", checkInDate + " " + checkInTime);
        return "home";
    }
}
