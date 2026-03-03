package com.example.mission02.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {
    @GetMapping("/login")
    public String getLogin() {
        return "login/login";
    }

    @GetMapping("/logout")
    public String getLogout() {
        return "login/logout";
    }
}
