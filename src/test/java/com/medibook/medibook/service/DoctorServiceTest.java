package com.medibook.medibook.service;

import com.medibook.medibook.dto.DoctorCreateRequest;
import com.medibook.medibook.dto.DoctorResponse;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.entity.Doctor;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class DoctorServiceTest
{
    @Mock
    private DoctorRepository doctorRepository;

    @Mock
    private UserService userService;

    @InjectMocks
    private DoctorService doctorService;

    private Doctor testDoctor;

    @BeforeEach
    void setUp()
    {
        User testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("lekarz@test.pl");
        testUser.setFirstName("Adam");
        testUser.setLastName("Nowak");

        testDoctor = new Doctor();
        testDoctor.setId(1L);
        testDoctor.setUser(testUser);
        testDoctor.setSpecialization("Kardiolog");
        testDoctor.setDescription("Specjalista chorób serca");
    }

    @Test
    void findById_shouldReturnDoctor_whenDoctorExists()
    {
        when(doctorRepository.findById(1L)).thenReturn(Optional.of(testDoctor));

        DoctorResponse result = doctorService.findById(1L);

        assertEquals("lekarz@test.pl", result.email());
        assertEquals("Adam", result.firstName());
        assertEquals("Nowak", result.lastName());

        verify(doctorRepository, times(1)).findById(1L);
    }

    @Test
    void findById_shouldThrowException_whenDoctorNotFound()
    {
        when(doctorRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> {
            doctorService.findById(99L);
        });
    }

    @Test
    void create_shouldSaveDoctor_whenUserHasNoProfile()
    {
        DoctorCreateRequest request = new DoctorCreateRequest(1L, "Kardiolog", "Opis");

        when(doctorRepository.findByUserId(1L)).thenReturn(Optional.empty());
        when(userService.findEntityById(1L)).thenReturn(testDoctor.getUser());
        when(doctorRepository.save(any(Doctor.class))).thenReturn(testDoctor);

        DoctorResponse result = doctorService.create(request);

        assertEquals("Kardiolog", result.specialization());
        assertEquals("Adam", result.firstName());
        verify(doctorRepository, times(1)).save(any(Doctor.class));
    }

    @Test
    void create_shouldThrowException_whenUserAlreadyHasProfile()
    {
        DoctorCreateRequest request = new DoctorCreateRequest(1L, "Kardiolog", "Opis");

        when(doctorRepository.findByUserId(1L)).thenReturn(Optional.of(testDoctor));

        assertThrows(DuplicateResourceException.class, () -> {
            doctorService.create(request);
        });

        verify(doctorRepository, never()).save(any());
    }
}
