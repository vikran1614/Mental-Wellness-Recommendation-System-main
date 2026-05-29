package com.myweb.authmagic.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.myweb.authmagic.models.MyUser;
import com.myweb.authmagic.service.UserService;

@Controller
public class RegisterController {

    private final UserService userService;

    public RegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        // Prepare an empty MyUser object for form binding
        model.addAttribute("user", new MyUser());
        return "register"; // Returns register.html from templates
    }

    @PostMapping("/register")
    public String registerUser(@ModelAttribute("user") MyUser user) {
        // Save the user with encrypted password
        userService.registerUser(user);
        // Redirect to login page with a success parameter
        return "redirect:/login?registered";
    }
}
