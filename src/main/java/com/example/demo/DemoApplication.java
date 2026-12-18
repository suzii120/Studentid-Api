package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping(value = "/pattern", produces = "text/plain")
    public String getPattern(
            @RequestParam(defaultValue = "4") int a,
            @RequestParam(defaultValue = "5") int b) {
        
        StringBuilder result = new StringBuilder();

        for (int i = 0; i <= a; i++) {
            for (int j = 0; j <= b; j++) {
                if (i == 0 || i == a || j == 0 || j == b) {
                    result.append("*");
                } else {
                    result.append(" ");
                }
            }
            result.append("\n");
        }

        return result.toString();
    }
}
