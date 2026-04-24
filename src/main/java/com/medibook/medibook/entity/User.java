package com.medibook.medibook.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;
import com.fasterxml.jackson.annotation.JsonProperty;

@Getter
@Setter
@Entity // tabela w bazie danych
@Table(name = "users")
public class User
{
    @Id // Primary Key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // nadawanie kolejnego ID
    private Long id;    // BIGINT / BIGSERIAL

    @Email(message = "Nieprawidłowy format email")
    @NotBlank(message = "Email jest wymagany")
    @Column(nullable = false, unique = true, length = 50)
    private String email;

    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)
    @NotBlank(message = "Hasło jest wymagane")
    @Size(min = 8, message = "Hasło musi mieć min. 8 znaków")
    @Column(nullable = false)
    private String password;

    @NotBlank(message = "Imię jest wymagane")
    @Column(name = "first_name", nullable = false, length = 50)
    private String firstName;

    @NotBlank(message = "Nazwisko jest wymagane")
    @Column(name = "last_name", nullable = false, length = 50)
    private String lastName;

    @Column(length = 20)
    private String phone;

    @JdbcTypeCode(SqlTypes.NAMED_ENUM)
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role = Role.PATIENT;

    @Column(nullable = false)
    private Boolean enabled = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    public enum Role
    {
        PATIENT, DOCTOR, ADMIN
    }
}
