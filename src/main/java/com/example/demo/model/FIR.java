package com.example.demo.model;  // <-- your package

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class FIR {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String complainantName;
    private String crimeType;
    private String location;
    private String status;
    private String assignedOfficer;
    private LocalDateTime filedDate;

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getComplainantName() { return complainantName; }
    public void setComplainantName(String complainantName) { this.complainantName = complainantName; }
    public String getCrimeType() { return crimeType; }
    public void setCrimeType(String crimeType) { this.crimeType = crimeType; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getAssignedOfficer() { return assignedOfficer; }
    public void setAssignedOfficer(String assignedOfficer) { this.assignedOfficer = assignedOfficer; }
    public LocalDateTime getFiledDate() { return filedDate; }
    public void setFiledDate(LocalDateTime filedDate) { this.filedDate = filedDate; }
}