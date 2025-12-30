package com.event_platform.test.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {
    @GetMapping("/protected")
    public String protectedEndpoint() {
        return "Доступ разрешён!";
    }
}
