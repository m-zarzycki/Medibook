package com.medibook.medibook.controller;

import com.medibook.medibook.dto.DoctorCreateRequest;
import com.medibook.medibook.dto.DoctorResponse;
import com.medibook.medibook.service.DoctorService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController
{
    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService)
    {
        this.doctorService = doctorService;
    }

    @GetMapping
    public List<DoctorResponse> findAll()
    {
        return doctorService.findAll();
    }

    @GetMapping("/{id}")
    public DoctorResponse findById(@PathVariable Long id)
    {
        return doctorService.findById(id);
    }

    @GetMapping("/specialization/{specialization}")
    public List<DoctorResponse> findBySpecialization(@PathVariable String specialization)
    {
        return doctorService.findBySpecialization(specialization);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public DoctorResponse create(@Valid @RequestBody DoctorCreateRequest doctor)
    {
        return doctorService.create(doctor);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id)
    {
        doctorService.deleteById(id);
    }
}
