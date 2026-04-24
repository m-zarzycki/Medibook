package com.medibook.medibook.dto;

public record DoctorResponse (
        Long id,
        String firstName,
        String lastName,
        String email,
        String specialization,
        String description
) {}
