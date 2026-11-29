package ru.ksu.hotel_web.home;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import ru.ksu.hotel_web.room.entity.RoomEntity;
import ru.ksu.hotel_web.room.repository.RoomRepository;
import org.springframework.ui.Model;

import java.util.List;

@Controller
@AllArgsConstructor
public class HomeController {
    private final RoomRepository roomRepository;

    @GetMapping("/")
    public String home(Model model) {
        List<RoomEntity> rooms = roomRepository.findAll();

        model.addAttribute("appName", "Система бронирования гостиницы");
        model.addAttribute("welcomeMessage", "Добро пожаловать в нашу гостиницу!");
        model.addAttribute("rooms", rooms);
        model.addAttribute("isUnderMaintenance", false);

        return "home";
    }
}
