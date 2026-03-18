package com.example.spring_boot_essentials.controller;

import com.example.spring_boot_essentials.entity.Student;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@RestController
public class StudentController {

    private List<Student> studentList = new ArrayList<>();

    // 1. Point d'entrée Hello World
    @GetMapping("/hello-world")
    public ResponseEntity<String> helloWorld() {
        return ResponseEntity
                .status(HttpStatus.OK)
                .header("Content-Type", "text/plain")
                .header("X-Custom-Header", "my custom value")
                .body("Hello world!");
    }

    // 2. Question A : GET /welcome
    @GetMapping("/welcome")
    public ResponseEntity<String> welcome(@RequestParam(name = "name", required = false) String name) {
        if (name == null || name.isEmpty()) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("Le paramètre 'name' est requis.");
        }
        return ResponseEntity.ok("Welcome " + name);
    }

    // 3. Question B : POST /students
    @PostMapping("/students")
    public ResponseEntity<String> addStudents(@RequestBody List<Student> students) {
        try {
            this.studentList.addAll(students);
            String responseBody = studentList.stream()
                    .map(Student::getFirstName)
                    .collect(Collectors.joining(", "));

            return ResponseEntity.status(HttpStatus.CREATED).body(responseBody);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    // 4. Question C : GET /students
    @GetMapping("/students")
    public ResponseEntity<String> getStudents(@RequestHeader(name = "Accept", required = false) String acceptHeader) {
        try {
            if (acceptHeader == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }

            if (!acceptHeader.equals("text/plain") && !acceptHeader.equals("application/json")) {
                return ResponseEntity.status(HttpStatus.NOT_IMPLEMENTED).build();
            }

            String responseBody = studentList.stream()
                    .map(Student::getFirstName)
                    .collect(Collectors.joining(", "));
            return ResponseEntity.ok(responseBody);

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}