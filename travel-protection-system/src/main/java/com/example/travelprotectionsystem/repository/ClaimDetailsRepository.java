package com.example.travelprotectionsystem.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.travelprotectionsystem.model.ClaimDetails;

public interface ClaimDetailsRepository
        extends JpaRepository<ClaimDetails, Integer> {
}