package com.myweb.authmagic.controller;

import com.myweb.authmagic.models.Doctor;
import com.myweb.authmagic.models.Slot;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Controller
public class DoctorController {

    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public DoctorController(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/home")
    public String home(Model model) {
        return "home";
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/alldoctors")
    public String getAllDoctorDetails(@RequestParam String patientName,
                                      @RequestParam String eventDateTime,
                                      Model model) {

        List<Doctor> doctorList = new ArrayList<>();
        List<Map<String, Object>> doctorsFromDb = jdbcTemplate.queryForList("SELECT * FROM doctors");

        for (Map<String, Object> row : doctorsFromDb) {
            Doctor doctor = new Doctor();
            doctor.setId((Integer) row.get("id"));
            doctor.setName((String) row.get("name"));
            doctor.setDepartment((String) row.get("department"));
            doctor.setEmail((String) row.get("email"));

            // Initialize slots
            List<Slot> allSlots = new ArrayList<>();
            for (int i = 9; i <= 17; i++) {
                if (i < 12 || (i >= 14 && i <= 17)) {
                    Slot slot = new Slot();
                    slot.setTime(i + ":00");
                    allSlots.add(slot);
                }
            }
            doctor.setSlots(allSlots);

            doctorList.add(doctor);
        }

        // Remove booked slots
        List<Map<String, Object>> bookedAppointments = jdbcTemplate.queryForList(
                "SELECT * FROM appointments WHERE date = ?", eventDateTime);

        for (Map<String, Object> row : bookedAppointments) {
            int doctorId = (Integer) row.get("doctor_id");
            String bookedTime = (String) row.get("time");
            doctorList.stream()
                    .filter(d -> d.getId() == doctorId)
                    .forEach(d -> d.getSlots().removeIf(slot -> slot.getTime().equals(bookedTime)));
        }

        model.addAttribute("eventDateTime", eventDateTime);
        model.addAttribute("patientName", patientName);
        model.addAttribute("users", doctorList);
        return "all-doctors";
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @GetMapping("/doctor/{id}")
    public String getDoctorsSlots(@PathVariable int id, Model model) {

        List<Map<String, Object>> doctorList = jdbcTemplate.queryForList("SELECT * FROM doctors WHERE id = ?", id);

        if (doctorList.isEmpty()) {
            model.addAttribute("errorMessage", "Doctor not found");
            return "doctor-slots";
        }

        Map<String, Object> row = doctorList.get(0);
        Doctor doctor = new Doctor();
        doctor.setId((Integer) row.get("id"));
        doctor.setName((String) row.get("name"));
        doctor.setDepartment((String) row.get("department"));
        doctor.setEmail((String) row.get("email"));

        // Initialize slots
        List<Slot> allSlots = new ArrayList<>();
        for (int i = 9; i <= 17; i++) {
            if (i < 12 || (i >= 14 && i <= 17)) {
                Slot slot = new Slot();
                slot.setTime(i + ":00");
                allSlots.add(slot);
            }
        }

        model.addAttribute("doctor", doctor);
        model.addAttribute("slots", allSlots);
        return "doctor-slots";
    }

    @CrossOrigin(origins = "http://localhost:3000")
    @PostMapping("/doctor/{id}")
    public String bookDoctorsSlots(@PathVariable int id,
                                   @RequestParam(required = false) List<String> selectedSlots,
                                   @RequestParam(required = false) String email,
                                   @RequestParam(required = false) String eventDateTime,
                                   @RequestParam(required = false) String patientName,
                                   Model model) {

        if (selectedSlots != null) {
            for (String slot : selectedSlots) {
                jdbcTemplate.update(
                        "INSERT INTO appointments(doctor_id, date, time, patient) VALUES (?, ?, ?, ?)",
                        id, eventDateTime, slot, patientName
                );
            }
        }

        return "slot-booked";
    }
}
