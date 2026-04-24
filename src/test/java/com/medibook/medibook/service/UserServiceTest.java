package com.medibook.medibook.service;

import com.medibook.medibook.dto.UserCreateRequest;
import com.medibook.medibook.dto.UserResponse;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;
import static org.mockito.ArgumentMatchers.any;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest
{
    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    private User testUser;

    @BeforeEach
    void setUp()
    {
        testUser = new User();
        testUser.setId(1L);
        testUser.setEmail("jan@test.pl");
        testUser.setPassword("zakodowaneHaslo");
        testUser.setFirstName("Jan");
        testUser.setLastName("Kowalski");
        testUser.setPhone("600100200");
    }

    @Test
    void findById_shouldReturnUser_whenUserExists()
    {
        when(userRepository.findById(1L)).thenReturn(Optional.of(testUser));

        UserResponse result = userService.findById(1L);

        assertEquals("jan@test.pl", result.email());
        assertEquals("Jan", result.firstName());
        assertEquals("Kowalski", result.lastName());

        verify(userRepository, times(1)).findById(1L);
    }

    @Test
    void findById_shouldThrowException_whenUserNotFound()
    {
        when(userRepository.findById(99L)).thenReturn(Optional.empty());
        assertThrows(ResourceNotFoundException.class, () -> {
            userService.findById(99L);
        });
    }

    @Test
    void create_shouldSaveUser_whenEmailIsNew()
    {
        UserCreateRequest request = new UserCreateRequest(
                "anna@test.pl", "haslo12345", "Anna", "Nowak", "600200300"
        );

        when(userRepository.existsByEmail("anna@test.pl")).thenReturn(false);
        when(passwordEncoder.encode("haslo12345")).thenReturn("zakodowaneHaslo");
        when(userRepository.save(any(User.class))).thenReturn(testUser);

        UserResponse result = userService.create(request);

        assertNotNull(result);
        verify(passwordEncoder, times(1)).encode("haslo12345");
        verify(userRepository, times(1)).save(any(User.class));
    }

    @Test
    void create_shouldThrowException_whenEmailExists()
    {
        UserCreateRequest request = new UserCreateRequest(
                "jan@test.pl", "haslo12345", "Jan", "Kowalski", null
        );

        when(userRepository.existsByEmail("jan@test.pl")).thenReturn(true);

        assertThrows(DuplicateResourceException.class, () -> {
            userService.create(request);
        });

        verify(userRepository, never()).save(any());
    }
}