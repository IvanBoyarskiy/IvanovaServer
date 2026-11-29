package ru.ksu.hotel_web.booking.report;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.ksu.hotel_web.booking.entity.BookingEntity;
import ru.ksu.hotel_web.booking.enums.BookingStatus;
import ru.ksu.hotel_web.booking.service.BookingService;

import java.time.LocalDate;
import java.util.List;

@Controller
@AllArgsConstructor
@RequestMapping("/bookings/report")
public class BookingReportController {

    private final BookingService bookingService;

    @GetMapping()
    public String showReport(Model model) {
        LocalDate today = LocalDate.now();
        LocalDate nextWeek = today.plusDays(7);

        List<BookingEntity> upcomingBookings = bookingService.getBookingsByDateRange(today, nextWeek);
        long pendingCount = bookingService.getBookingsCountByStatus(BookingStatus.PENDING);

        model.addAttribute("upcomingBookings", upcomingBookings);
        model.addAttribute("pendingCount", pendingCount);
        model.addAttribute("today", today);
        model.addAttribute("nextWeek", nextWeek);

        return "booking-report";
    }
}
