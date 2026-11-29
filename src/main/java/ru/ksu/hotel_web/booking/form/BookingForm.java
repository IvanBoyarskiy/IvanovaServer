package ru.ksu.hotel_web.booking.form;

import jakarta.validation.constraints.*;
import lombok.Data;

import java.time.LocalDate;

@Data
public class BookingForm {

    @NotNull(message = "Необходимо выбрать номер")
    private Long roomId;

    @NotNull(message = "Укажите дату заезда")
    @FutureOrPresent(message = "Дата заезда не может быть в прошлом")
    private LocalDate startDate;

    @NotNull(message = "Укажите дату выезда")
    @FutureOrPresent(message = "Дата выезда не может быть в прошлом")
    private LocalDate endDate;

    @Min(value = 1, message = "Количество гостей должно быть не менее 1")
    @Max(value = 10, message = "Максимальное количество гостей - 10")
    private Integer numberOfGuests;
}
