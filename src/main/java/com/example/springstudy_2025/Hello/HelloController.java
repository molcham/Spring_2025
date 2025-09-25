package com.example.springstudy_2025.Hello;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;

@RestController
@RequestMapping("/")
class HelloController {
    @GetMapping({ "/","/hello"})
    public String hello() {
        return "Hello World";
    }
}
