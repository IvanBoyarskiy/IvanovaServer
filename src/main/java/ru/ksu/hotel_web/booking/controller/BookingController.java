package ru.ksu.hotel_web.booking.controller;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.ksu.hotel_web.booking.service.BookingService;

@Controller
@RequestMapping("/bookings")
@AllArgsConstructor
public class BookingController {
    private final BookingService bookingService;

    @GetMapping("/{id}")
    public String viewBooking(@PathVariable("id") Long id, Model model) {
        return bookingService.getBookingById(id)
                .map(booking -> {
                    model.addAttribute("booking", booking);
                    return "booking-details";
                })
                .orElse("error");
    }
}
