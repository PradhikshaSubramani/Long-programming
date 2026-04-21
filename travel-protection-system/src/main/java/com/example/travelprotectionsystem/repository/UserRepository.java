package com.example.travelprotectionsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.travelprotectionsystem.model.User;

public interface UserRepository extends JpaRepository<User, Integer> {

    boolean existsByEmail(String email);

    boolean existsByName(String name);

}