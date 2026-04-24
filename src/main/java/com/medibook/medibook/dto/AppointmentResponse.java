package com.medibook.medibook.dto;

import java.time.LocalDateTime;

public record AppointmentResponse (
        Long id,
        String patientFirstName,
        String patientLastName,
        String doctorFirstName,
        String doctorLastName,
        String doctorSpecialization,
        LocalDateTime startsAt,
        LocalDateTime endsAt,
        String status,
        String notes
) {}