package com.CustomerManagement.Controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class healthcheck {

    @GetMapping("/healthcheck")
    String healthcheck() {
        return "Working fine";
    }
}
