package com.example.travelprotectionsystem.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.travelprotectionsystem.model.User;
import com.example.travelprotectionsystem.repository.UserRepository;

@Service
public class UserService {

    @Autowired
    private UserRepository repository;
    public String saveUser(User user) {

        if (repository.existsByEmail(user.getEmail())) {
            return "Email already exists";
        }

        if (repository.existsByName(user.getName())) {
            return "Name already exists";
        }

        repository.save(user);

        return "User Registered Successfully";
    }

    public List<User> getAllUsers() {
        return repository.findAll();
    }

}