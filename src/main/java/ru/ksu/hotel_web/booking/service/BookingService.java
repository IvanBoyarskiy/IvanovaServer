package ru.ksu.hotel_web.booking.service;

import ru.ksu.hotel_web.booking.entity.BookingEntity;
import ru.ksu.hotel_web.booking.enums.BookingStatus;
import ru.ksu.hotel_web.booking.form.BookingForm;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface BookingService {

    BookingEntity createBooking(BookingForm form);

    Optional<BookingEntity> getBookingById(Long id);

    List<BookingEntity> getBookingsByDateRange(LocalDate start, LocalDate end);

    long getBookingsCountByStatus(BookingStatus status);
}
