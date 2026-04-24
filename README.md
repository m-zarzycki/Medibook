# Medibook

REST API do rezerwacji wizyt lekarskich. Backend napisany w Javie z użyciem Spring Boot.

## O projekcie

System umożliwia rejestrację pacjentów, tworzenie profili lekarzy i rezerwację wizyt z walidacją konfliktów terminów. API jest zabezpieczone tokenami JWT - dostęp do endpointów zależy od roli użytkownika (PATIENT, DOCTOR, ADMIN).

## Technologie

- Java 25
- Spring Boot 3
- Spring Security + JWT (jjwt)
- Spring Data JPA / Hibernate
- PostgreSQL
- Bean Validation
- Lombok
- JUnit 5 + Mockito
- Swagger / OpenAPI (springdoc)
- Maven

## Struktura projektu

```
src/main/java/com/medibook/medibook/
├── config/          # SecurityConfig, JwtAuthenticationFilter, SwaggerConfig
├── controller/      # REST kontrolery (User, Doctor, Appointment, Auth)
├── dto/             # Request/Response obiekty + Mappery
├── entity/          # Encje JPA (User, Doctor, Appointment)
├── exception/       # Wyjątki + GlobalExceptionHandler
├── repository/      # Interfejsy Spring Data JPA
└── service/         # Logika biznesowa + JwtService
```

## Baza danych

Trzy główne tabele:

- **users** — dane użytkowników (pacjenci, lekarze, admini) z enumem `user_role`
- **doctors** — profile lekarzy (specjalizacja, opis), powiązane z `users` przez `user_id`
- **appointments** — wizyty z relacjami do pacjenta i lekarza, przedziałem czasowym i statusem

## Endpointy API

### Autentykacja (publiczne)
| Metoda | URL | Opis |
|--------|-----|------|
| POST | `/api/auth/register` | Rejestracja nowego użytkownika |
| POST | `/api/auth/login` | Logowanie, zwraca token JWT |

### Lekarze (GET publiczne, POST/DELETE wymagają tokena)
| Metoda | URL | Opis |
|--------|-----|------|
| GET | `/api/doctors` | Lista wszystkich lekarzy |
| GET | `/api/doctors/{id}` | Lekarz po ID |
| GET | `/api/doctors/specialization/{spec}` | Lekarze po specjalizacji |
| POST | `/api/doctors` | Stworzenie profilu lekarza |
| DELETE | `/api/doctors/{id}` | Usunięcie profilu lekarza |

### Wizyty (wymagają tokena)
| Metoda | URL | Opis |
|--------|-----|------|
| GET | `/api/appointments` | Lista wszystkich wizyt |
| GET | `/api/appointments/{id}` | Wizyta po ID |
| GET | `/api/appointments/patient/{id}` | Wizyty pacjenta |
| GET | `/api/appointments/doctor/{id}` | Wizyty lekarza |
| POST | `/api/appointments` | Rezerwacja wizyty |
| DELETE | `/api/appointments/{id}` | Usunięcie wizyty |

### Użytkownicy (tylko ADMIN)
| Metoda | URL | Opis |
|--------|-----|------|
| GET | `/api/users` | Lista użytkowników |
| GET | `/api/users/{id}` | Użytkownik po ID |
| POST | `/api/users` | Dodanie użytkownika |
| DELETE | `/api/users/{id}` | Usunięcie użytkownika |

## Uruchomienie

1. Sklonuj repozytorium:
```bash
git clone https://github.com/m-zarzycki/Medibook.git
```

2. Stwórz bazę danych PostgreSQL:
```sql
CREATE DATABASE medibook;
```

3. Skopiuj `application.properties.example` jako `application.properties` i uzupełnij dane:
```
spring.datasource.username=twoj_user
spring.datasource.password=twoje_haslo
jwt.secret=TwojTajnyKluczMinimum256Bitow
```

4. Uruchom aplikację:
```bash
mvn spring-boot:run
```

5. Dokumentacja API dostępna pod: `http://localhost:8080/swagger-ui/index.html`

## Przykład użycia

Rejestracja:
```bash
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"email":"jan@test.pl","password":"haslo12345","firstName":"Jan","lastName":"Kowalski"}'
```

Odpowiedź zawiera token JWT, który należy dołączyć do kolejnych żądań w nagłówku `Authorization: Bearer <token>`.

## Testy

```bash
mvn test
```

Testy jednostkowe pokrywają logikę serwisów (UserService, DoctorService) z użyciem Mockito.
