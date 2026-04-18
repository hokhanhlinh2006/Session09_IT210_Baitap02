package org.baitap02_session09.controller;

import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/home")
    public String homePage(
            @CookieValue(value = "guest_name", defaultValue = "Khách lạ") String guestName,
            Model model) {

        String message = guestName.equals("Khách lạ")
                ? "Chào khách lạ!"
                : "Chào mừng " + guestName + " trở lại!";

        model.addAttribute("msg", message);
        model.addAttribute("guestName", guestName);

        return "home"; // tên file JSP
    }

    // giả lập lưu cookie sau khi nhập tên
    @PostMapping("/save-name")
    public String saveName(@RequestParam("name") String name,
                           HttpServletResponse response) {

        Cookie cookie = new Cookie("guest_name", name);
        cookie.setMaxAge(60 * 60 * 24); // 1 ngày
        cookie.setPath("/");

        response.addCookie(cookie);

        return "redirect:/home";
    }
}