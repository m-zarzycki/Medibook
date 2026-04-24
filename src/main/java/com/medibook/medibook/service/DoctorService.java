package com.medibook.medibook.service;

import com.medibook.medibook.dto.DoctorCreateRequest;
import com.medibook.medibook.dto.DoctorMapper;
import com.medibook.medibook.dto.DoctorResponse;
import com.medibook.medibook.entity.Doctor;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService
{
    private final DoctorRepository doctorRepository;
    private final UserService userService;

    public DoctorService(DoctorRepository doctorRepository, UserService userService)
    {
        this.doctorRepository = doctorRepository;
        this.userService = userService;
    }

    public List<DoctorResponse> findAll()
    {
        return doctorRepository.findAll()
                .stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }

    public DoctorResponse findById(Long id)
    {
        Doctor doctor = doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono doktora o id: " + id));
        return DoctorMapper.toResponse(doctor);
    }

    public Doctor findEntityById(Long id)
    {
        return doctorRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono doktora o id: " + id));
    }

    public List<DoctorResponse> findBySpecialization(String specialization)
    {
        return doctorRepository.findBySpecialization(specialization)
                .stream()
                .map(DoctorMapper::toResponse)
                .toList();
    }

    public DoctorResponse create(DoctorCreateRequest request)
    {
        if (doctorRepository.findByUserId(request.userId()).isPresent())
        {
            throw new DuplicateResourceException("Ten użytkownik ma już profil lekarza");
        }

        User user = userService.findEntityById(request.userId());

        Doctor doctor = new Doctor();
        doctor.setUser(user);
        doctor.setSpecialization(request.specialization());
        doctor.setDescription(request.description());

        Doctor saved = doctorRepository.save(doctor);
        return DoctorMapper.toResponse(saved);
    }

    public void deleteById(Long id)
    {
        if(!doctorRepository.existsById(id))
        {
            throw new ResourceNotFoundException("Nie znaleziono lekarza o id: " + id);
        }
        doctorRepository.deleteById(id);
    }
}
