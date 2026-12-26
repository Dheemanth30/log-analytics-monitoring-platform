package com.loganalytics.log_monitoring.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class TestController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello! API is working";
    }

    @GetMapping("/users")
    public String getUsers() {
        return "Fetching all users";
    }

    @GetMapping("/login")
    public String login() {
        return "User logged in successfully";
    }
}