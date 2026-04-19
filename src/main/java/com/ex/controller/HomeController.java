package com.ex.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home(
            @CookieValue(value = "user_lang", required = false, defaultValue = "vi") String lang,
            Model model) {
        model.addAttribute("lang", lang);
        return "index";
    }

    @GetMapping("/success")
    public String success() {
        return "success";
    }
}
