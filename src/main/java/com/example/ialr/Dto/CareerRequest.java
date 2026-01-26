package com.example.ialr.Dto;//package ai.rightleft.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CareerRequest {
    @NotBlank public String fullName;
    @Email @NotBlank public String email;

    public String phone;
    public String roleApplied;
    public String experience;
    public String portfolioUrl;
    public String message;
}
