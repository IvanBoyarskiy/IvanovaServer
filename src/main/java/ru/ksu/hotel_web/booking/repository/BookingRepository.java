package ru.ksu.hotel_web.booking.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import ru.ksu.hotel_web.booking.entity.BookingEntity;
import ru.ksu.hotel_web.booking.enums.BookingStatus;

import java.time.LocalDate;
import java.util.List;

public interface BookingRepository extends JpaRepository<BookingEntity, Long> {

    // Поиск бронирований по диапазону дат заезда
    List<BookingEntity> findByBookingStartDateBetween(LocalDate start, LocalDate end);

    // Подсчет бронирований по статусу
    long countByBookingStatus(BookingStatus status);

    // Нахождение всех бронирований, где номер находится на определенном этаже
    @Query("SELECT b FROM BookingEntity b WHERE b.room.roomFloor = :floor AND b.bookingStatus = :status")
    List<BookingEntity> findBookingsByFloorAndStatus(@Param("floor") Integer floor,
                                                     @Param("status") BookingStatus status);
}
