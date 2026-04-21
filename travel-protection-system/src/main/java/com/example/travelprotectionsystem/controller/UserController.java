package com.example.travelprotectionsystem.controller;

import org.springframework.web.bind.annotation.*;

import java.util.List;

import com.example.travelprotectionsystem.model.User;
import com.example.travelprotectionsystem.service.UserService;
@CrossOrigin(origins = "*")
@RestController
@RequestMapping("/users")

public class UserController {

    private final UserService service;

    public UserController(UserService service) {
        this.service = service;
    }

    @PostMapping("/add")
    public String addUser(@RequestBody User user) {

        return service.saveUser(user);

    }
    @PostMapping("/login")
    public String loginUser(@RequestBody User user) {

        List<User> users = service.getAllUsers();

        for (User u : users) {

            if (
                    u.getEmail().equals(user.getEmail())
                            &&
                            u.getPassword().equals(user.getPassword())
            ) {

                return "Login Success";

            }

        }

        return "Invalid Email or Password";

    }

    @GetMapping("/all")
    public List<User> getUsers() {

        return service.getAllUsers();

    }
    @GetMapping("/login")
    public String loginPage() {
        return "Login API is working";
    }

}