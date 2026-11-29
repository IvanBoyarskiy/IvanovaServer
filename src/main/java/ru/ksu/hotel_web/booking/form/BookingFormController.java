package ru.ksu.hotel_web.booking.form;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import ru.ksu.hotel_web.booking.service.BookingService;
import ru.ksu.hotel_web.room.repository.RoomRepository;

@Controller
@RequestMapping("/bookings")
@AllArgsConstructor
public class BookingFormController {

    private final RoomRepository roomRepository;
    private final BookingService bookingService;

    @GetMapping("/new")
    public String showBookingForm(Model model) {
        model.addAttribute("bookingForm", new BookingForm());
        model.addAttribute("rooms", roomRepository.findAll());
        return "booking-form";
    }

    @PostMapping("/new")
    public String processBookingForm(
            @Valid @ModelAttribute("bookingForm") BookingForm form,
            BindingResult bindingResult,
            Model model) {

        if (form.getStartDate() != null && form.getEndDate() != null) {
            if (!form.getEndDate().isAfter(form.getStartDate())) {
                bindingResult.rejectValue("endDate", "error.endDate",
                        "Дата выезда должна быть позже даты заезда");
            }
        }

        if (bindingResult.hasErrors()) {
            model.addAttribute("rooms", roomRepository.findAll());
            return "booking-form";
        }

        bookingService.createBooking(form);

        return "redirect:/bookings/success";
    }

    @GetMapping("/success")
    public String bookingSuccess() {
        return "booking-success";
    }
}
