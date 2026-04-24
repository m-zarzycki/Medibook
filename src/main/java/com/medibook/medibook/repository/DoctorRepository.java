package com.medibook.medibook.repository;

import com.medibook.medibook.entity.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.List;

public interface DoctorRepository extends JpaRepository<Doctor, Long>
{
    List<Doctor> findBySpecialization(String specialization);

    Optional<Doctor> findByUserId(Long userId);
}