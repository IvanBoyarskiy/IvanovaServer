package ru.ksu.hotel_web.about;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

@Controller
@RequestMapping("/about")
public class AboutController {

    @GetMapping()
    public String about(Model model) {
        model.addAttribute("appName", "Система бронирования гостиницы");
        model.addAttribute("version", "1.0.0");
        model.addAttribute("appDescription", "Учебный проект для демонстрации безопасности веб-приложений");

        model.addAttribute("launchDate", LocalDate.now());

        model.addAttribute("isUnderMaintenance", false);

        List<String> features = Arrays.asList(
                "Просмотр доступных номеров",
                "Оформление бронирования",
                "Управление статусами броней (для сотрудников)",
                "Защита от уязвимостей (IDOR, CSRF, SQLi)"
        );
        model.addAttribute("features", features);

        return "about";
    }
}
