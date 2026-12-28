package com.example.demo;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private final String greeting;

    public HelloController(@Value("${GREETING:Bonjour}") String greeting) {
        this.greeting = greeting;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Bonjour depuis Spring Boot!";
    }

    @GetMapping("/greet")
    public String greet() {
        return greeting + " depuis Spring Boot!";
    }
}
