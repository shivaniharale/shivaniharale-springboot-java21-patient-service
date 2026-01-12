package com.example.patientservice.dto;

public record PatientRequest(
        String name,
        String email,
        int age
) {}
