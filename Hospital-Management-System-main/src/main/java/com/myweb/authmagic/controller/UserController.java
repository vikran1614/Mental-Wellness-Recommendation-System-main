package com.myweb.authmagic.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.myweb.authmagic.models.Doctor;

@Controller
public class UserController {

    private final AdminController adminController;

    // Inject AdminController
    public UserController(AdminController adminController) {
        this.adminController = adminController;
    }

    @GetMapping("/doctors")
    public String viewDoctors(Model model) {
        // Get doctors from AdminController method
        List<Doctor> doctors = adminController.getDoctors();
        model.addAttribute("doctors", doctors);
        return "doctors-list"; // Returns doctors-list.html
    }
}
