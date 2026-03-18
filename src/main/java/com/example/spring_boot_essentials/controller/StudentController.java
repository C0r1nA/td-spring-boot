package com.example.spring_boot_essentials.controller;

import com.example.spring_boot_essentials.entity.Student;
import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {
    private List<Student> studentList = new ArrayList<>();

    // Question A : Route GET /welcome
    @GetMapping("/welcome")
    public String welcome(@RequestParam(name = "name") String name) {
        return "Welcome " + name;
    }

    // Question B : Route POST /students
    @PostMapping("/students")
    public String addStudents(@RequestBody List<Student> students) {
        this.studentList.addAll(students);

        return studentList.stream()
                .map(Student::getFirstName)
                .collect(Collectors.joining(", "));
    }

    // Question C : Route GET /students
    @GetMapping("/students")
    public String getStudents(@RequestHeader(name = "Accept") String acceptHeader) {
        if ("text/plain".equals(acceptHeader)) {
            return studentList.stream()
                    .map(Student::getFirstName)
                    .collect(Collectors.joining(", "));
        } else {
            return "Format non supporté";
        }
    }
}