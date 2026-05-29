package com.myweb.authmagic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class LoginController {

    @GetMapping("/login")
    public String loginPage() {
        // Returns the login.html template from src/main/resources/templates
        return "login";
    }

    @GetMapping("/logout-success")
    public String logoutPage() {
        // Optional: Redirect here after successful logout
        return "logout"; // Make sure you have logout.html if using this
    }
}
