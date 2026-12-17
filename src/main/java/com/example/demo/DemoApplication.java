package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;
import java.util.Map;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/id")
    public Map<String, Object> id(
            @RequestParam String student,
            @RequestParam int rollno) {
        return Map.of(
            "student", student,
            "rollno", rollno,
            "email", student + "@gmail.com"
        );
    }
}
