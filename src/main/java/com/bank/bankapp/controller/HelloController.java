package com.bank.bankapp.controller;

import com.bank.bankapp.model.User;
import com.bank.bankapp.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

// получает запросы и отдает ответы
@RestController
public class HelloController {

    private final UserService userService;

    public HelloController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/user")
    public User getUser() {
        return userService.getDefaultUser();
    }
    @GetMapping("/users/{id}")
    public User getUserById(@PathVariable Long id) {
        return userService.getUserById(id);
    }

    @GetMapping("/users")
    public List<User> getUsers() {
        return userService.getAllUsers();
    }

    @PostMapping("/users")
    public void addUser(@RequestBody User user) {
        userService.addUser(user);
    }
}