package com.servicetech.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Health_check {
    @GetMapping("/health-check")
    public String healthcheck(){
        return "Hello, Springboot project is ready";

    }
}
