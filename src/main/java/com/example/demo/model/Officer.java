package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name = "officers")
public class Officer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String name;

    @Column(name = "badge_number", nullable = false)
    private String badgeNumber;

    // ✅ THIS IS THE IMPORTANT FIX
    @Column(name = "officer_rank", nullable = false)
    private String rank;

    @Column(nullable = false)
    private String station;

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private String status;

    public Officer() {}

    public Officer(Integer id, String name, String badgeNumber,
                   String rank, String station, String phone, String status) {
        this.id = id;
        this.name = name;
        this.badgeNumber = badgeNumber;
        this.rank = rank;
        this.station = station;
        this.phone = phone;
        this.status = status;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getBadgeNumber() { return badgeNumber; }
    public void setBadgeNumber(String badgeNumber) { this.badgeNumber = badgeNumber; }

    public String getRank() { return rank; }
    public void setRank(String rank) { this.rank = rank; }

    public String getStation() { return station; }
    public void setStation(String station) { this.station = station; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}