    package com.medibook.medibook.dto;

    import jakarta.validation.constraints.Email;
    import jakarta.validation.constraints.NotBlank;
    import jakarta.validation.constraints.Size;

    public record UserCreateRequest (
            @NotBlank(message = "Email jest wymagany") @Email(message = "Nieprawidłowy format email") String email,
            @NotBlank(message = "Hasło jest wymagane") @Size(min = 8, message = "Hasło musi zawierać min. 8 znaków") String password,
            @NotBlank(message = "Imię jest wymagane") String firstName,
            @NotBlank(message = "Nazwisko jest wymagane") String lastName,
            String phone
    ) {}