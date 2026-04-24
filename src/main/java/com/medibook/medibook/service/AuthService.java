package com.medibook.medibook.service;

import com.medibook.medibook.dto.AuthResponse;
import com.medibook.medibook.dto.LoginRequest;
import com.medibook.medibook.dto.RegisterRequest;
import com.medibook.medibook.entity.User;
import com.medibook.medibook.exception.DuplicateResourceException;
import com.medibook.medibook.exception.ResourceNotFoundException;
import com.medibook.medibook.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService
{
       private final UserRepository userRepository;
       private final PasswordEncoder passwordEncoder;
       private final JwtService jwtService;

       public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService)
       {
           this.userRepository = userRepository;
           this.passwordEncoder = passwordEncoder;
           this.jwtService = jwtService;
       }

       public AuthResponse register(RegisterRequest request)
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

           String token = jwtService.generateToken(
                   saved.getId(),
                   saved.getEmail(),
                   saved.getRole().name()
           );

           return new AuthResponse(token, "Bearer", saved.getId(), saved.getEmail(), saved.getRole().name());
       }

       public AuthResponse login(LoginRequest request)
       {
           User user = userRepository.findByEmail(request.email())
                   .orElseThrow(() -> new ResourceNotFoundException("Nieprawidłowy email lub hasło"));

           if (!passwordEncoder.matches(request.password(), user.getPassword()))
           {
               throw new ResourceNotFoundException("Nieprawidłowy email lub hasło");
           }

           String token = jwtService.generateToken(
                   user.getId(),
                   user.getEmail(),
                   user.getRole().name()
           );

           return new AuthResponse(token, "Bearer", user.getId(), user.getEmail(), user.getRole().name());
       }
}
