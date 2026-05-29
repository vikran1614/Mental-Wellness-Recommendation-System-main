package com.myweb.authmagic.controller;

import com.myweb.authmagic.models.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
public class AppointmentController {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public AppointmentController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/appointments")
    public String getAllUserAppointmentDetails(@RequestParam String userName, Model model) {
        String sql = "SELECT * FROM appointments WHERE patient = ?";
        List<Appointment> appointmentsList = jdbcTemplate.query(sql,
                new Object[]{userName},
                new BeanPropertyRowMapper<>(Appointment.class));

        model.addAttribute("username", userName);
        model.addAttribute("appointments", appointmentsList);
        return "all-appointments";
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/allappointments")
    public String getAllAppointmentDetails(@RequestParam String userName, Model model) {
        String sql = "SELECT * FROM appointments";
        List<Appointment> appointmentsList = jdbcTemplate.query(sql,
                new BeanPropertyRowMapper<>(Appointment.class));

        model.addAttribute("username", userName);
        model.addAttribute("appointments", appointmentsList);
        return "all-appointments";
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/deleteappointments")
    public String deleteAppointments(@RequestParam String userName,
                                     @RequestParam(required = false) List<Long> appointmentIdList,
                                     Model model) {
        if (appointmentIdList != null) {
            String sql = "DELETE FROM appointments WHERE id = ?";
            for (Long appointmentId : appointmentIdList) {
                jdbcTemplate.update(sql, appointmentId);
            }
        }
        model.addAttribute("username", userName);
        return "delete-appointments";
    }
}
