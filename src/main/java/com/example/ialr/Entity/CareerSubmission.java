package com.example.ialr.Entity;//package ai.rightleft.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Document("career_submissions")
public class CareerSubmission {
    @Id
    private String id;

    private String fullName;
    private String email;
    private String phone;
    private String roleApplied; // e.g. "Frontend", "AI Engineer"
    private String experience;  // string for simplicity
    private String portfolioUrl;
    private String message;

    private boolean reviewed;
    private Instant createdAt = Instant.now();

    public CareerSubmission() {}

    public String getId() { return id; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getRoleApplied() { return roleApplied; }
    public void setRoleApplied(String roleApplied) { this.roleApplied = roleApplied; }

    public String getExperience() { return experience; }
    public void setExperience(String experience) { this.experience = experience; }

    public String getPortfolioUrl() { return portfolioUrl; }
    public void setPortfolioUrl(String portfolioUrl) { this.portfolioUrl = portfolioUrl; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }

    public boolean isReviewed() { return reviewed; }
    public void setReviewed(boolean reviewed) { this.reviewed = reviewed; }

    public Instant getCreatedAt() { return createdAt; }
    public void setCreatedAt(Instant createdAt) { this.createdAt = createdAt; }
}
