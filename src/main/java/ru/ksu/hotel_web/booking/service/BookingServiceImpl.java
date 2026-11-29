package ru.ksu.hotel_web.booking.service;

import lombok.AllArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.ksu.hotel_web.booking.entity.BookingEntity;
import ru.ksu.hotel_web.booking.enums.BookingStatus;
import ru.ksu.hotel_web.booking.form.BookingForm;
import ru.ksu.hotel_web.booking.repository.BookingRepository;
import ru.ksu.hotel_web.room.entity.RoomEntity;
import ru.ksu.hotel_web.room.repository.RoomRepository;
import ru.ksu.hotel_web.user.entity.UserEntity;
import ru.ksu.hotel_web.user.repository.UserRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookingServiceImpl implements BookingService {

    private final BookingRepository bookingRepository;
    private final RoomRepository roomRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public BookingEntity createBooking(BookingForm form) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        String username = auth.getName();

        UserEntity guest = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Пользователь не найден: " + username));

        RoomEntity room = roomRepository.findById(form.getRoomId())
                .orElseThrow(() -> new IllegalArgumentException(
                        "Номер с ID " + form.getRoomId() + " не найден"));

        BookingEntity booking = new BookingEntity();
        booking.setGuest(guest);
        booking.setRoom(room);
        booking.setBookingStartDate(form.getStartDate());
        booking.setBookingEndDate(form.getEndDate());
        booking.setNumberOfGuests(form.getNumberOfGuests());
        booking.setBookingStatus(BookingStatus.PENDING);

        return bookingRepository.save(booking);
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<BookingEntity> getBookingById(Long id) {
        Optional<BookingEntity> bookingOpt = bookingRepository.findById(id);

        if (bookingOpt.isPresent()) {
            BookingEntity booking = bookingOpt.get();

            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            assert auth != null;
            String currentUsername = auth.getName();

            boolean isEmployee = auth.getAuthorities().stream()
                    .anyMatch(a -> {
                        String authority = a.getAuthority();
                        assert authority != null;
                        return authority.equals("EMPLOYEE");
                    });

            if (!isEmployee && !booking.getGuest().getUsername().equals(currentUsername)) {
                throw new org.springframework.security.access.AccessDeniedException(
                        "Доступ к чужому бронированию запрещен"
                );
            }
        }
        return bookingOpt;
    }

    @Override
    @Transactional(readOnly = true)
    public List<BookingEntity> getBookingsByDateRange(LocalDate start, LocalDate end) {
        return bookingRepository.findByBookingStartDateBetween(start, end);
    }

    @Override
    @Transactional(readOnly = true)
    public long getBookingsCountByStatus(BookingStatus status) {
        return bookingRepository.countByBookingStatus(status);
    }
}
