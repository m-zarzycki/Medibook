package com.medibook.medibook.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record DoctorCreateRequest (
        @NotNull(message = "ID użytkownika jest wymagane") Long userId,
        @NotBlank(message = "Specjalizacja jest wymagana") String specialization,
        String description
) {}