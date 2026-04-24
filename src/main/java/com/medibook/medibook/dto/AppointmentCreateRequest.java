package com.medibook.medibook.dto;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record AppointmentCreateRequest (
        @NotNull(message = "ID pacjenta jest wymagane") Long patientId,
        @NotNull(message = "ID doktora jest wymagane") Long doctorId,
        @NotNull(message = "Data rozpoczęcia jest wymagana") LocalDateTime startsAt,
        @NotNull(message = "Data zakończenia jest wymagana") LocalDateTime endsAt,
        String notes
) {}

