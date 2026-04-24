package com.medibook.medibook.dto;

import com.medibook.medibook.entity.Appointment;

public class AppointmentMapper
{
    public static AppointmentResponse toResponse(Appointment appointment)
    {
        return new AppointmentResponse (
                appointment.getId(),
                appointment.getPatient().getFirstName(),
                appointment.getPatient().getLastName(),
                appointment.getDoctor().getUser().getFirstName(),
                appointment.getDoctor().getUser().getLastName(),
                appointment.getDoctor().getSpecialization(),
                appointment.getStartsAt(),
                appointment.getEndsAt(),
                appointment.getStatus().name(),
                appointment.getNotes()
        );
    }
}
