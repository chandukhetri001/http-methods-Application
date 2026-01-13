package com.example.HTTP_method_Application.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class HelloController {

    // GET
    @GetMapping("/hello")
    public String hello() {
        return "Hello from Spring Boot!";
    }

    // POST with @RequestBody
    @PostMapping("/message")
    public String saveMessage(@RequestBody String message) {
        return "Received: " + message;
    }

    // PUT
    @PutMapping("/update")
    public String update(@RequestBody String data) {
        return "Updated: " + data;
    }

    // DELETE
    @DeleteMapping("/delete")
    public String delete() {
        return "Deleted successfully";
    }
}

