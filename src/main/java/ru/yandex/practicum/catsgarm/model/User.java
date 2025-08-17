package ru.yandex.practicum.catsgarm.model;

import lombok.Data;
import lombok.EqualsAndHashCode;

import java.time.Instant;

@Data
@EqualsAndHashCode(of = {"email"})
public class User {
    Long id;
    String username;
    final String email;
    String password;
    Instant registrationDate;
}
