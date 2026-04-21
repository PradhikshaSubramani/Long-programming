package com.example.travelprotectionsystem.model;

import jakarta.persistence.*;

@Entity
@Table(name = "claims")

public class Claim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private int id;

    private String userEmail;

    private String incidentType;

    private String document;
    private String createdDate;
    private String status;

    public Claim() {}

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getIncidentType() {
        return incidentType;
    }

    public void setIncidentType(String incidentType) {
        this.incidentType = incidentType;
    }

    public String getDocument() {
        return document;
    }

    public void setDocument(String document) {
        this.document = document;
    }
    public String getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(String createdDate) {
        this.createdDate = createdDate;
    }
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

}