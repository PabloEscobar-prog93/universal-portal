package ru.test.model;

import lombok.*;

import java.util.Objects;
import java.util.UUID;

@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
@EqualsAndHashCode(of = "id")
public class User {

    private UUID id;

    private String username;

    private String email;

    private String password;

    private String avatar;
}
