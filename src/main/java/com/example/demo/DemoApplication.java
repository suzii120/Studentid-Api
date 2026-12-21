package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@SpringBootApplication
@RestController
public class DemoApplication {
    
    @Autowired
    private PatternRepository repository;

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
    @GetMapping("/ping")
    public String ping() {
        return "OK";
    }

    @GetMapping(value = "/pattern", produces = "text/plain")
    public String getPattern(
            @RequestParam(defaultValue = "8") int a,
            @RequestParam(defaultValue = "9") int b) {
        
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

        String output = result.toString();
        repository.save(new PatternRecord(a, b, output));
        return output;
    }

    @GetMapping("/history")
    
    public List<PatternRecord> getHistory() {
        return repository.findAll();
    }
   
    

    @GetMapping("/order")
    public String placeOrder(@RequestParam(defaultValue = "email") String type) {
        NotificationService notification = switch (type.toLowerCase()) {
            case "sms" -> new SmsService();
            case "popup" -> new PopUpNotificationService();
            default -> new EmailService();
        };

        OrderService order = new OrderService(notification);
        order.placeOrder();

        return "Order placed! (" + type.toUpperCase() + " notification sent)";
    }
}

