package com.example.demo;

import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {

    @GetMapping("/user")
    public Map<String, Object> getUser() {

        Map<String, Object> user = new HashMap<>();

        user.put("id", 1);
        user.put("name", "Yashi");
        user.put("email", "yashi@gmail.com");

        return user;
    }
}