package com.example.hospital_management_system.Controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // meaning this class will be handling the api request
public class TestController {
    @GetMapping("/test")
    public String test() {
        return "hospital management system is running ";
    }
}
