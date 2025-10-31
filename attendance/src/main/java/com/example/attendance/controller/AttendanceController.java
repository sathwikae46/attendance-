package com.example.attendance.controller;

import com.example.attendance.model.Attendance;
import com.example.attendance.repository.AttendanceRepository;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/attendance")
@CrossOrigin
public class AttendanceController {
    private final AttendanceRepository attendanceRepo;

    public AttendanceController(AttendanceRepository attendanceRepo) {
        this.attendanceRepo = attendanceRepo;
    }

    @GetMapping
    public List<Attendance> getAll() {
        return attendanceRepo.findAll();
    }

    @PostMapping("/mark")
    public Attendance mark(@RequestBody Attendance attendance) {
        attendance.setDate(LocalDate.now());
        return attendanceRepo.save(attendance);
    }

    @GetMapping("/today")
    public List<Attendance> today() {
        return attendanceRepo.findByDate(LocalDate.now());
    }

    @GetMapping("/student/{id}")
    public List<Attendance> getByStudent(@PathVariable String id) {
        return attendanceRepo.findByStudentId(id);
    }
}
