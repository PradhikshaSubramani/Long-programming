package com.example.travelprotectionsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.travelprotectionsystem.model.Claim;

public interface ClaimRepository
        extends JpaRepository<Claim, Integer> {
}