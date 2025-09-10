package com.sahaaya.backend;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    private List<User> users = new ArrayList<>();

    // Register a user
    @PostMapping("/register")
    public String registerUser(@RequestBody User user) {
        users.add(user);
        return "User " + user.getName() + " registered successfully!";
    }

    // List all users
    @GetMapping("/all")
    public List<User> getAllUsers() {
        return users;
    }
}
