package com.medibook.medibook.service;

import com.medibook.medibook.dto.AppointmentCreateRequest;
import com.medibook.medibook.dto.AppointmentMapper;
import com.medibook.medibook.dto.AppointmentResponse;
import com.medibook.medibook.entity.Appointment;
import com.medibook.medibook.entity.Doctor;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.AppointmentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AppointmentService
{
    private final AppointmentRepository appointmentRepository;
    private final UserService userService;
    private final DoctorService doctorService;

    public AppointmentService(AppointmentRepository appointmentRepository, UserService userService, DoctorService doctorService)
    {
        this.appointmentRepository = appointmentRepository;
        this.userService = userService;
        this.doctorService = doctorService;
    }

    public List<AppointmentResponse> findAll()
    {
        return appointmentRepository.findAll()
            .stream()
            .map(AppointmentMapper::toResponse)
            .toList();
    }

    public AppointmentResponse findById(Long id)
    {
        Appointment appointment = appointmentRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono wizyty o id: " + id));
        return AppointmentMapper.toResponse(appointment);
    }

    public List<AppointmentResponse> findByPatientId(Long patientId)
    {
        return appointmentRepository.findByPatientId(patientId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    public List<AppointmentResponse> findByDoctorId(Long doctorId)
    {
        return appointmentRepository.findByDoctorId(doctorId)
                .stream()
                .map(AppointmentMapper::toResponse)
                .toList();
    }

    public AppointmentResponse create(AppointmentCreateRequest request)
    {
        User patient = userService.findEntityById(request.patientId());
        Doctor doctor = doctorService.findEntityById(request.doctorId());

        List<Appointment> conflicts = appointmentRepository
                .findByDoctorIdAndStartsAtLessThanAndEndsAtGreaterThan(
                        doctor.getId(),
                        request.endsAt(),
                        request.startsAt()
                );

        if (!conflicts.isEmpty())
        {
            throw new DuplicateResourceException("Lekarz ma już wizytę w tym terminie");
        }

        Appointment appointment = new Appointment();
        appointment.setPatient(patient);
        appointment.setDoctor(doctor);
        appointment.setStartsAt(request.startsAt());
        appointment.setEndsAt(request.endsAt());
        appointment.setNotes(request.notes());

        Appointment saved = appointmentRepository.save(appointment);
        return AppointmentMapper.toResponse(saved);
    }

    public void deleteById(Long id)
    {
        if(!appointmentRepository.existsById(id))
        {
            throw new ResourceNotFoundException("Nie znaleziono wizyty o id: " + id);
        }
        appointmentRepository.deleteById(id);
    }
}
