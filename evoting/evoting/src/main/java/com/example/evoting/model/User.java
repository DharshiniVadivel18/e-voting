package com.example.evoting.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String fullName;

    @Column(unique = true, nullable = false)
    private String email; // ADDED BACK

    @Column(unique = true, nullable = false)
    private String aadharNumber;

    @Column(nullable = false)
    private String mobileNumber;

    @Column(unique = true, nullable = false)
    private String voterId;

    private String address;

    @Enumerated(EnumType.STRING)
    private UserRole role;

    private boolean verified = false;
    private LocalDateTime registeredAt;

    public enum UserRole {
        VOTER, ADMIN
    }

    // Constructors
    public User() {}

    public User(String username, String password, String fullName, String email,
                String aadharNumber, String mobileNumber, String voterId,
                String address, UserRole role) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email; // ADDED
        this.aadharNumber = aadharNumber;
        this.mobileNumber = mobileNumber;
        this.voterId = voterId;
        this.address = address;
        this.role = role;
        this.registeredAt = LocalDateTime.now();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getEmail() { return email; } // ADDED
    public void setEmail(String email) { this.email = email; } // ADDED
    public String getAadharNumber() { return aadharNumber; }
    public void setAadharNumber(String aadharNumber) { this.aadharNumber = aadharNumber; }
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public String getVoterId() { return voterId; }
    public void setVoterId(String voterId) { this.voterId = voterId; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public UserRole getRole() { return role; }
    public void setRole(UserRole role) { this.role = role; }
    public boolean isVerified() { return verified; }
    public void setVerified(boolean verified) { this.verified = verified; }
    public LocalDateTime getRegisteredAt() { return registeredAt; }
    public void setRegisteredAt(LocalDateTime registeredAt) { this.registeredAt = registeredAt; }
}