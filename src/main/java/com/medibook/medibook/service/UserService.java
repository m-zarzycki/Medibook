package com.medibook.medibook.service;

import com.medibook.medibook.dto.UserMapper;
import com.medibook.medibook.dto.UserResponse;
import com.medibook.medibook.dto.UserCreateRequest;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service    // logika biznesowa
public class UserService
{
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder)
    {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public List<UserResponse> findAll()
    {
        return userRepository.findAll()
                .stream()
                .map(UserMapper::toResponse)
                .toList();
    }

    public UserResponse findById(Long id)
    {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono użytkownika o id: " + id));
        return UserMapper.toResponse(user);
    }

    public User findEntityById(Long id)
    {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono użytkownika o id: " + id));
    }

    public UserResponse findByEmail(String email)
    {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Nie znaleziono użytkownika o email: " + email));
        return UserMapper.toResponse(user);
    }

    public UserResponse create(UserCreateRequest request)
    {
        if (userRepository.existsByEmail(request.email()))
        {
            throw new DuplicateResourceException("Email jest już zajęty");
        }

        User user = new User();
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setFirstName(request.firstName());
        user.setLastName(request.lastName());
        user.setPhone(request.phone());

        User saved = userRepository.save(user);
        return UserMapper.toResponse(saved);
    }

    public void deleteById(Long id)
    {
        if(!userRepository.existsById(id))
        {
            throw new ResourceNotFoundException("Nie znaleziono użytkownika o id: " + id);
        }
        userRepository.deleteById(id);
    }
}
