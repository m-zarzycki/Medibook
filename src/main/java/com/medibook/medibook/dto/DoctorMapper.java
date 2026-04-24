package com.medibook.medibook.dto;

import com.medibook.medibook.entity.Doctor;

public class DoctorMapper
{
    public static DoctorResponse toResponse(Doctor doctor)
    {
        return new DoctorResponse(
                doctor.getId(),
                doctor.getUser().getFirstName(),
                doctor.getUser().getLastName(),
                doctor.getUser().getEmail(),
                doctor.getSpecialization(),
                doctor.getDescription()
        );
    }
}
