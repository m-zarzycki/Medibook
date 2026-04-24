package com.medibook.medibook.controller;

import com.medibook.medibook.dto.AppointmentCreateRequest;
import com.medibook.medibook.dto.AppointmentResponse;
import com.medibook.medibook.service.AppointmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/appointments")
public class AppointmentController
{
    private final AppointmentService appointmentService;

    public AppointmentController(AppointmentService appointmentService)
    {
        this.appointmentService = appointmentService;
    }

    @GetMapping
    public List<AppointmentResponse> findAll()
    {
        return appointmentService.findAll();
    }

    @GetMapping("/{id}")
    public AppointmentResponse findById(@PathVariable Long id)
    {
        return appointmentService.findById(id);
    }

    @GetMapping("/patient/{patientId}")
    public List<AppointmentResponse> findByPatientId(@PathVariable Long patientId)
    {
        return appointmentService.findByPatientId(patientId);
    }

    @GetMapping("/doctor/{doctorId}")
    public List<AppointmentResponse> findByDoctorId(@PathVariable Long doctorId)
    {
        return appointmentService.findByDoctorId(doctorId);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public AppointmentResponse create(@Valid @RequestBody AppointmentCreateRequest appointment)
    {
        return appointmentService.create(appointment);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id)
    {
        appointmentService.deleteById(id);
    }
}
