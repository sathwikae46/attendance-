package com.example.attendance.controller;

import com.example.attendance.model.Teacher;
import com.example.attendance.repository.TeacherRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@CrossOrigin
public class TeacherController {
    private final TeacherRepository teacherRepo;

    public TeacherController(TeacherRepository teacherRepo) {
        this.teacherRepo = teacherRepo;
    }

    @GetMapping
    public List<Teacher> getAll() {
        return teacherRepo.findAll();
    }

    @PostMapping
    public Teacher create(@RequestBody Teacher teacher) {
        return teacherRepo.save(teacher);
    }

    @PostMapping("/login")
    public String login(@RequestBody Teacher loginData) {
        Teacher teacher = teacherRepo.findByUsername(loginData.getUsername());
        if (teacher != null && teacher.getPassword().equals(loginData.getPassword())) {
            return "Login Successful";
        }
        return "Invalid Credentials";
    }
}
