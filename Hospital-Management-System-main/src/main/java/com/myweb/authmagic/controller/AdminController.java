package com.myweb.authmagic.controller;

import com.myweb.authmagic.models.Doctor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AdminController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @GetMapping("/update-doctors")
    public String updateDoctorsPage(Model model) {
        model.addAttribute("doctor", new Doctor()); // Empty doctor object for form
        List<Doctor> doctors = getDoctors();
        model.addAttribute("doctors", doctors); // List of doctors
        return "update-doctors";
    }

    @PostMapping("/update-doctors")
    public String addDoctor(@ModelAttribute Doctor doctor, Model model) {
        String sql = "INSERT INTO doctors (name, department, email) VALUES (?, ?, ?)";
        jdbcTemplate.update(sql, doctor.getName(), doctor.getDepartment(), doctor.getEmail());
        return "redirect:/admin/update-doctors"; // Redirect to refresh the page
    }

    public List<Doctor> getDoctors() {
        String sql = "SELECT * FROM doctors";
        return jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Doctor.class)); // Maps result set to Doctor objects automatically
    }
}
