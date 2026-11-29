package ru.ksu.hotel_web.dataseed;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import ru.ksu.hotel_web.booking.entity.BookingEntity;
import ru.ksu.hotel_web.booking.enums.BookingStatus;
import ru.ksu.hotel_web.booking.repository.BookingRepository;
import ru.ksu.hotel_web.room.entity.RoomEntity;
import ru.ksu.hotel_web.room.enums.RoomCategory;
import ru.ksu.hotel_web.room.repository.RoomRepository;
import ru.ksu.hotel_web.user.entity.UserEntity;
import ru.ksu.hotel_web.user.enums.UserRole;
import ru.ksu.hotel_web.user.repository.UserRepository;

import java.math.BigDecimal;
import java.time.LocalDate;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(
            UserRepository userRepo,
            RoomRepository roomRepo,
            BookingRepository bookingRepo,
            PasswordEncoder passwordEncoder) {

        return args -> {
            if (userRepo.count() == 0) {

                UserEntity guest1 = new UserEntity();
                guest1.setUsername("guest1");
                guest1.setEmail("guest1@mail.com");
                guest1.setUserPassword(passwordEncoder.encode("123"));
                guest1.setRole(UserRole.ROLE_GUEST);
                userRepo.save(guest1);

                UserEntity guest2 = new UserEntity();
                guest2.setUsername("guest2");
                guest2.setEmail("guest2@mail.com");
                guest2.setUserPassword(passwordEncoder.encode("123"));
                guest2.setRole(UserRole.ROLE_GUEST);
                userRepo.save(guest2);

                UserEntity employee1 = new UserEntity();
                employee1.setUsername("admin");
                employee1.setEmail("admin@hotel.com");
                employee1.setUserPassword(passwordEncoder.encode("admin"));
                employee1.setRole(UserRole.ROLE_EMPLOYEE);
                userRepo.save(employee1);

                RoomEntity room1 = new RoomEntity();
                room1.setRoomNumber("101");
                room1.setRoomFloor(1);
                room1.setRoomCategory(RoomCategory.STANDARD);
                room1.setRoomPrice(new BigDecimal("3000.00"));
                roomRepo.save(room1);

                RoomEntity room2 = new RoomEntity();
                room2.setRoomNumber("202");
                room2.setRoomFloor(2);
                room2.setRoomCategory(RoomCategory.DELUXE);
                room2.setRoomPrice(new BigDecimal("5000.00"));
                roomRepo.save(room2);

                RoomEntity room3 = new RoomEntity();
                room3.setRoomNumber("303");
                room3.setRoomFloor(3);
                room3.setRoomCategory(RoomCategory.SUITE);
                room3.setRoomPrice(new BigDecimal("10000.00"));
                roomRepo.save(room3);

                BookingEntity booking1 = new BookingEntity();
                booking1.setGuest(guest1);
                booking1.setRoom(room1);
                booking1.setBookingStartDate(LocalDate.now().plusDays(5));
                booking1.setBookingEndDate(LocalDate.now().plusDays(8));
                booking1.setNumberOfGuests(2);
                booking1.setBookingStatus(BookingStatus.APPROVED);
                booking1.setApprovedBy(employee1);
                bookingRepo.save(booking1);

                BookingEntity booking2 = new BookingEntity();
                booking2.setGuest(guest2);
                booking2.setRoom(room2);
                booking2.setBookingStartDate(LocalDate.now().plusDays(10));
                booking2.setBookingEndDate(LocalDate.now().plusDays(14));
                booking2.setNumberOfGuests(1);
                booking2.setBookingStatus(BookingStatus.PENDING);
                booking2.setApprovedBy(null);
                bookingRepo.save(booking2);

                BookingEntity booking3 = new BookingEntity();
                booking3.setGuest(guest1);
                booking3.setRoom(room3);
                booking3.setBookingStartDate(LocalDate.now().plusDays(20));
                booking3.setBookingEndDate(LocalDate.now().plusDays(25));
                booking3.setNumberOfGuests(4);
                booking3.setBookingStatus(BookingStatus.APPROVED);
                booking3.setApprovedBy(employee1);
                bookingRepo.save(booking3);

                System.out.println("Тестовые данные успешно загружены!");
            }
        };
    }

}