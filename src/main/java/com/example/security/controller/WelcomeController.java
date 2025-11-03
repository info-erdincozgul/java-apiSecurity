package com.example.security.controller;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@AllArgsConstructor
@RestController
@RequestMapping("/welcome")
public class WelcomeController {
    @GetMapping
    public String welcome() {
        return "hello team";
    }
}
