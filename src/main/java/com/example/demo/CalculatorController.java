package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import java.util.LinkedHashMap;
import java.util.Map;

@RestController
public class CalculatorController {

    @GetMapping("/calculate")
    public Map<String, Object> calculate(
            @RequestParam(defaultValue = "10") int a,
            @RequestParam(defaultValue = "5") int b,
            @RequestParam(defaultValue = "1") int operator) {

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("a", a);
        response.put("b", b);
        response.put("operator", operator);

        switch (operator) {
            case 1:
                response.put("operation", "Addition");
                response.put("result", a + b);
                response.put("message", "Break The Mould👍");
                break;
            case 2:
                response.put("operation", "Subtraction");
                response.put("result", a - b);
                response.put("message", "It Seems to me");
                break;
            case 3:
                response.put("operation", "Division");
                if (b == 0) {
                    response.put("error", "Invalid division");
                } else {
                    response.put("result", a / b);
                    response.put("message", "Take it easy😊");
                }
                break;
            case 4:
                response.put("operation", "Multiplication");
                response.put("result", a * b);
                response.put("message", "☺The Elephant In The Room👌😢");
                break;
            case 5:
                response.put("operation", "Modulo");
                if (b == 0) {
                    response.put("error", "Invalid division");
                } else {
                    response.put("result", a % b);
                    response.put("message", "In my Opinion");
                }
                break;
            default:
                response.put("error", "Invalid operator");
        }

        return response;
    }
}
