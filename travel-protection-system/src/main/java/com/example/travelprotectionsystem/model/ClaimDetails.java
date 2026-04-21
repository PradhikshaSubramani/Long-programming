package com.example.travelprotectionsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "claim_details")

public class ClaimDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    private int claimId;

    private double amount;

    private String incidentDate;

    private String location;

    public ClaimDetails() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getClaimId() {
        return claimId;
    }

    public void setClaimId(int claimId) {
        this.claimId = claimId;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getIncidentDate() {
        return incidentDate;
    }

    public void setIncidentDate(String incidentDate) {
        this.incidentDate = incidentDate;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

}